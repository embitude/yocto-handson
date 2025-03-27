DESCRIPTION = "Prints Hello World"

A ?= "value1"
C ?= "value2"
C ?= "value3"
D ?= "value4"
D = "value5"

VAR1 = "jumps over"
VAR2 = "${VAR1} the lazy dog"
VAR1 = "falls on"
VAR3 = "The rain in Spain ${VAR1} the plain"
VAR4 := "The quick brown fox ${VAR2}"

VARI1 = "123"
VARI2 := "test ${VARI1}"
VARI1 = "456"
VARI3 := "${VARI1} ${VARI4}"
VARI4 = "cval"
VARI4 := "${VARI4}append"

DATE = "${@time.strftime('%A %B %d, %Y', time.gmtime())}"
TODAY := "TODAY is: ${DATE}"

do_foo() {
	echo "values  are ${A} ${B} ${C}"
	echo "${TODAY}"

}
addtask foo
