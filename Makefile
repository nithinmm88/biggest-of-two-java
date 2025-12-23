JAVAC=javac
JAVA=java
SRC=src/main/java
PKG=com/company/app
MAIN=BiggestOfTwo

build:
	$(JAVAC) $(SRC)/$(PKG)/$(MAIN).java

run: build
	$(JAVA) -cp $(SRC) $(PKG).$(MAIN)

clean:
	rm -f $(SRC)/$(PKG)/*.class
