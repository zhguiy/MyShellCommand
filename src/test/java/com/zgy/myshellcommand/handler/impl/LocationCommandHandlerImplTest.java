package com.zgy.myshellcommand.handler.impl;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.common.IOUtils;
import net.schmizz.sshj.connection.channel.direct.Session;
import org.junit.jupiter.api.Test;
import org.springframework.shell.command.CommandContext;

import java.io.IOException;


class LocationCommandHandlerImplTest {




    @Test
    void test(){
        CommandContext ctx=null;
        LocationCommandHandlerImpl locationCommandHandler = new LocationCommandHandlerImpl();
        locationCommandHandler.useLocalCmd(ctx);
    }

    @Test
    void test1(){
        SSHClient ssh = new SSHClient();

        try {
            ssh.loadKnownHosts();
            ssh.connect("127.0.0.1");
            ssh.authPassword("zhengguiyang", "zhguiy");

            Session session = ssh.startSession();
            Session.Command cmd = session.exec("ls -l");

            System.out.println(IOUtils.readFully(cmd.getInputStream()).toString());

            cmd.join();
            session.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                ssh.disconnect();
            } catch (IOException e) {
                // 忽略
            }
        }
    }
}