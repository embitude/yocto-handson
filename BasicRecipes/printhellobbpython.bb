DESCRIPTION = "Prints Hello World"
PN = 'printhellobbpython'
PV = '1'

python do_foo:prepend() {
    bb.plain("first")
}

python do_foo() {
    bb.plain("second")
}

python do_foo:append() {
    bb.plain("third")
}
addtask do_foo
