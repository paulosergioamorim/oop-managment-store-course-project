CC = javac
RUNTIME = java
OUTDIR = target
SOURCE = $(wildcard src/*.java src/**/*.java)
EXEC_CLASS = Main

make_outdir:
	mkdir -p $(OUTDIR)

run:
	$(RUNTIME) -cp $(OUTDIR) $(EXEC_CLASS)

build: $(SOURCE)
	$(CC) -d $(OUTDIR) $(SOURCE)

clean:
	rm -rf $(OUTDIR)/*
