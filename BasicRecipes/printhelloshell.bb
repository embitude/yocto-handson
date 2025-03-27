DESCRIPTION = "Prints Hello World"
PN = 'printhelloshell'
PV = '1'

do_some_function() {
	echo "Hello SHell"
	bbplain First
}
addtask some_function

python do_build() {
   bb.plain("Hello Universe");
   bb.plain("********************");
   bb.plain("*                  *");
   bb.plain("*  Hello, World!   *");
   bb.plain("*                  *");
   bb.plain("********************");
}
