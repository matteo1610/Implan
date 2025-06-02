// stack init
move SP FP
pushr FP
move SP AL
pushr AL

storei A0 0

pushr A0
storei A0 1

pushr A0
storei A0 1

pushr A0
storei A0 5
pushr A0
storei A0 3
pushr A0
storei A0 2
popr T1
mul T1 A0
popr A0
popr T1
add T1 A0
popr A0

pushr A0
move AL T1
store A0 -4(T1)
pushr A0
storei A0 10
popr T1
addi T1 1
bleq T1 A0 label2
storei A0 0
b label3
label2:
storei A0 1
label3:
pushr A0
move AL T1
store A0 -4(T1)
pushr A0
storei A0 20
popr T1
bleq A0 T1 label4
storei A0 0
b label5
label4:
storei A0 1
label5:
popr T1
add A0 T1
popr A0
storei T1 1
bleq T1 A0 label6
storei A0 0
b label7
label6:
storei A0 1
label7:
storei T1 1
beq A0 T1 label0
storei A0 1
b label1
label0:
storei A0 0
label1:
pushr A0
storei A0 1
popr T1
mul A0 T1
popr A0
storei T1 1
bleq T1 A0 label8
storei A0 0
b label9
label8:
storei A0 1
label9:

pushr A0
push function0
push function1
push function2
push function3
push function4
push function5
storei A0 1
pushr A0
storei A0 0
storei T1 1
beq A0 T1 label34
storei A0 1
b label35
label34:
storei A0 0
label35:
popr T1
mul A0 T1
popr A0
storei T1 1
bleq T1 A0 label36
storei A0 0
b label37
label36:
storei A0 1
label37:
storei T1 0
beq A0 T1 label32
// true branch
storei A0 100
b label33
label32:
// false branch
storei A0 0
label33:

pushr A0
push function6
push function7
push function8
push function9
storei A0 0
pushr A0
storei A0 1
popr T1
mul A0 T1
popr A0
storei T1 1
bleq T1 A0 label46
storei A0 0
b label47
label46:
storei A0 1
label47:

pushr A0
storei A0 1
pushr A0
storei A0 0
popr T1
add A0 T1
popr A0
storei T1 1
bleq T1 A0 label50
storei A0 0
b label51
label50:
storei A0 1
label51:
pushr A0
storei A0 0
pushr A0
storei A0 1
storei T1 1
beq A0 T1 label52
storei A0 1
b label53
label52:
storei A0 0
label53:
popr T1
add A0 T1
popr A0
storei T1 1
bleq T1 A0 label54
storei A0 0
b label55
label54:
storei A0 1
label55:
popr T1
mul A0 T1
popr A0
storei T1 1
bleq T1 A0 label56
storei A0 0
b label57
label56:
storei A0 1
label57:
storei T1 1
beq A0 T1 label48
storei A0 1
b label49
label48:
storei A0 0
label49:

pushr A0
push function10
pushr FP
move AL T1
pushr T1
move SP FP
addi FP 2
move FP AL
subi AL 1
jsub function2
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
pushr T1
storei A0 4
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function1
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
pushr T1
storei A0 7
pushr A0
storei A0 3
pushr A0
move SP FP
addi FP 4
move FP AL
subi AL 1
jsub function0
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
pushr T1
storei A0 2
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function3
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
pushr T1
storei A0 3
pushr A0
storei A0 3
pushr A0
move SP FP
addi FP 4
move FP AL
subi AL 1
jsub function4
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
pushr FP
move AL T1
pushr T1
move SP FP
addi FP 2
move FP AL
subi AL 1
jsub function5
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
pushr T1
storei A0 5
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function6
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
pushr FP
move AL T1
pushr T1
storei A0 4
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function7
pushr FP
move AL T1
pushr T1
move SP FP
addi FP 2
move FP AL
subi AL 1
jsub function9
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
pushr T1
storei A0 2
pushr A0
storei A0 3
pushr A0
storei A0 4
pushr A0
move SP FP
addi FP 5
move FP AL
subi AL 1
jsub function10
popr T1
add T1 A0
popr A0
move AL T1
load A0 -1(T1)
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -12(T1)
popr T1
add T1 A0
popr A0
//clearing stack
addi SP 21
halt

function0:
// function prologue
pushr RA
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -2(T1)
popr T1
addi A0 1
bleq A0 T1 label12
storei A0 0
b label13
label12:
storei A0 1
label13:
storei T1 0
beq A0 T1 label10
// true branch
move AL T1
store A0 -1(T1)
b label11
label10:
// false branch
move AL T1
store A0 -2(T1)
label11:

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 2
pop
popr FP
move FP AL
subi AL 1
rsub RA

function1:
// function prologue
pushr RA
move AL T1
store A0 -1(T1)
pushr A0
storei A0 0
popr T1
beq A0 T1 label16
storei A0 0
b label17
label16:
storei A0 1
label17:
storei T1 0
beq A0 T1 label14
// true branch
storei A0 1
b label15
label14:
// false branch
move AL T1
store A0 -1(T1)
pushr A0
pushr FP
move AL T1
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
jsub function1
popr T1
mul T1 A0
popr A0
label15:

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function2:
// function prologue
pushr RA
move AL T1
store T1 0(T1)
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
add T1 A0
popr A0
move AL T1
store T1 0(T1)
load A0 -1(T1)

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 0
pop
popr FP
move FP AL
subi AL 1
rsub RA

function11:
// function prologue
pushr RA
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -1(T1)
popr T1
add T1 A0
popr A0

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function12:
// function prologue
pushr RA
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -1(T1)
popr T1
mul T1 A0
popr A0

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function3:
// function prologue
pushr RA
push function11
push function12
pushr FP
move AL T1
pushr T1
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
jsub function11
pushr A0
move SP FP
addi FP 3
move FP AL
subi AL 1
jsub function12

// remove local variables
addi SP 2

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function4:
// function prologue
pushr RA
storei A0 0

pushr A0
// if condition
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -2(T1)
popr T1
beq A0 T1 label20
storei A0 1
b label21
label20:
storei A0 0
label21:
pushr A0
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -2(T1)
popr T1
bleq T1 A0 label22
storei A0 0
b label23
label22:
storei A0 1
label23:
popr T1
mul A0 T1
popr A0
storei T1 1
bleq T1 A0 label24
storei A0 0
b label25
label24:
storei A0 1
label25:
pushr A0
storei A0 0
popr T1
add A0 T1
popr A0
storei T1 1
bleq T1 A0 label26
storei A0 0
b label27
label26:
storei A0 1
label27:
storei T1 0
beq A0 T1 label18
// then branch
pushr AL
move SP AL
addi AL 1
move AL T1
store T1 0(T1)
store A0 -1(T1)
pushr A0
move AL T1
store T1 0(T1)
store A0 -2(T1)
popr T1
add T1 A0
popr A0
move AL T1
store T1 0(T1)
load A0 -4(T1)
addi SP 0
popr AL
b label19
label18:
// else branch
pushr AL
move SP AL
addi AL 1
move AL T1
store T1 0(T1)
store A0 -1(T1)
pushr A0
move AL T1
store T1 0(T1)
store A0 -2(T1)
popr T1
sub T1 A0
popr A0
storei T1 0
sub T1 A0
popr A0
move AL T1
store T1 0(T1)
load A0 -4(T1)
addi SP 0
popr AL
label19:
move AL T1
store A0 -4(T1)

// remove local variables
addi SP 1

// function epilogue
popr RA
addi SP 2
pop
popr FP
move FP AL
subi AL 1
rsub RA

function5:
// function prologue
pushr RA
storei A0 0

pushr A0
label28:
move AL T1
store A0 -2(T1)
pushr A0
storei A0 5
popr T1
addi T1 1
bleq T1 A0 label30
storei A0 0
b label31
label30:
storei A0 1
label31:
storei T1 0
beq A0 T1 label29
pushr AL
move SP AL
addi AL 1
move AL T1
store T1 0(T1)
store A0 -2(T1)
pushr A0
storei A0 1
popr T1
add T1 A0
popr A0
move AL T1
store T1 0(T1)
load A0 -2(T1)
move AL T1
store T1 0(T1)
store T1 0(T1)
store A0 -1(T1)
pushr A0
move AL T1
store T1 0(T1)
store A0 -2(T1)
popr T1
add T1 A0
popr A0
move AL T1
store T1 0(T1)
store T1 0(T1)
load A0 -1(T1)
addi SP 0
popr AL
b label28
label29:

// remove local variables
addi SP 1

// function epilogue
popr RA
addi SP 0
pop
popr FP
move FP AL
subi AL 1
rsub RA

function6:
// function prologue
pushr RA
move AL T1
store A0 -1(T1)
pushr A0
storei A0 1
popr T1
add T1 A0
popr A0

pushr A0
move AL T1
store A0 -3(T1)

// remove local variables
addi SP 1

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function7:
// function prologue
pushr RA
// if condition
move AL T1
store A0 -1(T1)
pushr A0
storei A0 0
popr T1
addi A0 1
bleq A0 T1 label40
storei A0 0
b label41
label40:
storei A0 1
label41:
storei T1 0
beq A0 T1 label38
// then branch
pushr AL
move SP AL
addi AL 1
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
jsub function8
addi SP 0
popr AL
b label39
label38:
label39:

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function8:
// function prologue
pushr RA
// if condition
move AL T1
store A0 -1(T1)
pushr A0
storei A0 0
popr T1
addi A0 1
bleq A0 T1 label44
storei A0 0
b label45
label44:
storei A0 1
label45:
storei T1 0
beq A0 T1 label42
// then branch
pushr AL
move SP AL
addi AL 1
pushr FP
move AL T1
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
jsub function7
addi SP 0
popr AL
b label43
label42:
label43:

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 1
pop
popr FP
move FP AL
subi AL 1
rsub RA

function9:
// function prologue
pushr RA
move AL T1
store T1 0(T1)
store A0 -1(T1)
pushr A0
storei A0 999
popr T1
add T1 A0
popr A0
move AL T1
store T1 0(T1)
load A0 -1(T1)

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 0
pop
popr FP
move FP AL
subi AL 1
rsub RA

function10:
// function prologue
pushr RA
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -2(T1)
popr T1
add T1 A0
popr A0
pushr A0
move AL T1
store A0 -3(T1)
popr T1
addi A0 1
bleq A0 T1 label60
storei A0 0
b label61
label60:
storei A0 1
label61:
storei T1 0
beq A0 T1 label58
// true branch
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -2(T1)
popr T1
mul T1 A0
popr A0
b label59
label58:
// false branch
move AL T1
store A0 -1(T1)
pushr A0
move AL T1
store A0 -2(T1)
popr T1
add T1 A0
popr A0
pushr A0
move AL T1
store A0 -3(T1)
popr T1
add T1 A0
popr A0
label59:

// remove local variables
addi SP 0

// function epilogue
popr RA
addi SP 3
pop
popr FP
move FP AL
subi AL 1
rsub RA
