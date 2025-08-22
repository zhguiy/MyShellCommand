package com.zgy.myshellcommand.commandentity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SheetConfigEntity {
    private String SheetName;
    private String DataFileName;
    private String DataFileFieldSeparator;
    private String DataFileCharSet;
    private List<Integer> DataFileNumberTypeCols;
    private int ExcelStartRowNum;
    private int ExcelStartColNum;

}