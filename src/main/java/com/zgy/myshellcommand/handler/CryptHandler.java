package com.zgy.myshellcommand.handler;

import org.springframework.shell.command.CommandContext;

public interface CryptHandler {
    void cryptHelp();


    String encrypt(CommandContext ctx);

    String decrypt(CommandContext ctx);

    String readPasswd(CommandContext ctx);
}
