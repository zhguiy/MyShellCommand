package com.zgy.myshellcommand.commandentity;

import cn.hutool.json.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author zhengguiyang start
 * @create 2025-03-22 17:12
 */



@Data
@NoArgsConstructor
@AllArgsConstructor
public class MultiFileToExcelEntity implements Serializable {

    private static final long serialVersionUID = 8801600270623502208L;
    private List<FileToExcelEntity> fileToExcelEntities;

    @Override
    public String toString() {
        return JSONUtil.toJsonPrettyStr(this);
    }
}
