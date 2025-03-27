DESCRIPTION = "Prints Hello World"
PN = 'printhelloshellfn'
PV = '1'

do_foo() {
	echo first
	fn
}
addtask foo

fn:prepend() {
    echo second
}

fn() {
    echo third
}

do_foo:append() {
    echo fourth
}
