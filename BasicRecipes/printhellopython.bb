DESCRIPTION = "Prints Hello World"
PN = 'printhellopython'

def get_depends(d):
    if d.getVar('SOMECONDITION'):
        return "dependencywithcond"
    else:
        return "dependency"

SOMECONDITION = "1"
MDEPENDS = "${@get_depends(d)}"

do_foo() {
    echo "The value is ${MDEPENDS}"
}

addtask do_foo
