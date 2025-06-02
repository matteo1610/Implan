// stack init
move SP FP
pushr FP
move SP AL
pushr AL

storei A0 5

pushr A0
move AL T1
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
move AL T1
store A0 -1(T1)
pushr A0
storei A0 7
popr T1
add T1 A0
popr A0
//clearing stack
addi SP 3
halt
