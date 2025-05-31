// stack init
move SP FP
pushr FP
move SP AL
pushr AL

storei A0 10

pushr A0
push function0
pushr FP
move AL T1
pushr T1
move AL T1
store A0 -1(T1)
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function0
move AL T1
store A0 -1(T1)
//clearing stack
addi SP 4
halt

function1:
pushr RA
pushr FP
move AL T1
store T1 0(T1)
store T1 0(T1)
store T1 0(T1)
pushr T1
move AL T1
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
sub T1 A0
popr A0 
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function0
//removing local variables
addi SP 0
//resuming stack
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function0:
pushr RA
push function1
move AL T1
store A0 -1(T1)
pushr A0
storei A0 0
popr T1
addi A0 1
bleq A0 T1 label6
   storei A0 0
   b label7
label6:
   storei A0 1
label7:
storei T1 0
beq A0 T1 label0
//true branch
pushr FP
pushr AL
move SP FP
addi FP 2
move FP AL
subi AL 1
move AL T1
store T1 0(T1)
store T1 0(T1)
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
add T1 A0 
popr A0 
move AL T1
store T1 0(T1)
store T1 0(T1)
load A0 -1(T1)
pushr FP
move AL T1
store T1 0(T1)
store T1 0(T1)
store T1 0(T1)
pushr T1
move AL T1
store T1 0(T1)
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
sub T1 A0
popr A0 
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function0
addi SP 0
popr AL
popr FP
b label1
label0:
move AL T1
store A0 -1(T1)
pushr A0
storei A0 10
storei T1 0 
sub T1 A0 
popr A0
popr T1
addi A0 1
bleq A0 T1 label4
   storei A0 0
   b label5
label4:
   storei A0 1
label5:
storei T1 0
beq A0 T1 label2
//true branch
pushr FP
move AL T1
pushr T1
move AL T1
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
sub T1 A0
popr A0 
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function1
b label3
label2:
move AL T1
store T1 0(T1)
store A0 -1(T1)
pushr A0
storei A0 2
popr T1
sub T1 A0
popr A0 
move AL T1
store T1 0(T1)
load A0 -1(T1)
label3:
label1:
//removing local variables
addi SP 1
//resuming stack
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA
