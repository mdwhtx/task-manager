#!/usr/bin/env python3
"""Reproducible interactive command checks. Requires pexpect."""
import pexpect, sys, json
from pathlib import Path
root=Path(__file__).resolve().parents[1]
checks=[('TC-01','Empty list','list','No tasks'),('TC-02','Add task','add Prepare report','Added: 1 [open] Prepare report'),('TC-03','Reject blank title','add','Error: Title is required'),('TC-04','List tasks','list','1 [open] Prepare report'),('TC-05','Complete task','done 1','Completed: 1 [done] Prepare report'),('TC-06','Unknown ID','done 99','Error: Task not found: 99'),('TC-07','Search exact case','search Prepare','1 [done] Prepare report'),('TC-08','Search ignoring case','search prepare','1 [done] Prepare report'),('TC-09','Delete task','delete 1','Deleted: 1 [done] Prepare report'),('TC-10','List after deletion','list','No tasks')]
child=pexpect.spawn('java',['-jar',str(root/'target/task-manager-1.0.0.jar')],encoding='utf-8',timeout=5)
child.expect_exact('> ')
print(child.before.strip())
results=[]
for id,name,cmd,expected in checks:
    child.sendline(cmd)
    child.expect_exact('> ')
    lines=child.before.replace('\r','').splitlines()
    if lines and lines[0]==cmd: lines=lines[1:]
    actual='\n'.join(lines).strip()
    passed=actual==expected
    results.append(dict(id=id,name=name,command=cmd,expected=expected,actual=actual,status='PASS' if passed else 'FAIL'))
    print(f'{id} {name} | {"PASS" if passed else "FAIL"}')
    print(f'  > {cmd}\n  {actual}')
    if not passed: print(f'  Expected: {expected}')
child.sendline('exit'); child.expect(pexpect.EOF)
print(f'Result: {sum(r["status"]=="PASS" for r in results)}/{len(results)} passed')
if len(sys.argv)>1: Path(sys.argv[1]).write_text(json.dumps(results,indent=2),encoding='utf-8')
sys.exit(0 if all(r['status']=='PASS' for r in results) else 1)
