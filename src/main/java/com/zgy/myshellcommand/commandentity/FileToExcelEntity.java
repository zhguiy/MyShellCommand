package com.zgy.myshellcommand.commandentity;

import cn.hutool.json.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author zhengguiyang start
 * @create 2025-03-20 20:40
 */


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileToExcelEntity {
    private String ModuleExcel;
    private String InsertExcel;
    private int CommitRow;
    private List<SheetConfigEntity> sheetConfigEntities;

    @Override
    public String toString(){
        return JSONUtil.toJsonPrettyStr(this);
    }
}
