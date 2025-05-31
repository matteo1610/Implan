// stack init
move SP FP
pushr FP
move SP AL
pushr AL

storei A0 2

pushr A0
storei A0 0
storei T1 0
beq A0 T1 label0
//true branch
pushr FP
pushr AL
storei A0 18

pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
storei A0 20
move AL T1
load A0 -1(T1)
storei A0 1
storei T1 0
beq A0 T1 label2
//true branch
pushr FP
pushr AL
move SP FP
addi FP 2
move FP AL
subi AL 1
storei A0 60
move AL T1
store T1 0(T1)
load A0 -1(T1)
move AL T1
store T1 0(T1)
store A0 -1(T1)
addi SP 0
popr AL
popr FP
b label3
label2:
pushr FP
pushr AL
move SP FP
addi FP 2
move FP AL
subi AL 1
storei A0 1
move AL T1
store T1 0(T1)
load A0 -1(T1)
storei A0 1
addi SP 0
popr AL
popr FP
label3:
addi SP 1
popr AL
popr FP
b label1
label0:
pushr FP
pushr AL
move SP FP
addi FP 2
move FP AL
subi AL 1
storei A0 19
move AL T1
store T1 0(T1)
load A0 -1(T1)
move AL T1
store T1 0(T1)
store A0 -1(T1)
addi SP 0
popr AL
popr FP
label1:
//clearing stack
addi SP 3
halt
