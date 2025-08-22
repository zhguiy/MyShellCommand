package com.zgy.myshellcommand.handler;

import org.springframework.shell.command.CommandContext;

public interface FileToExcelHandler {

    void f2eHandle(CommandContext ctx);
    String cmdHandle(CommandContext ctx);
    String fileHandle(CommandContext ctx);
}
