package com.tekartik.sqflite.operation;

import com.tekartik.sqflite.SqlCommand;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class SqlErrorInfo {
    public static Map<String, Object> ColorUtils(Operation operation) {
        SqlCommand sqlCommandIsEnabledMessageCompanion = operation.IsEnabledMessageCompanion();
        HashMap map = new HashMap();
        map.put("sql", sqlCommandIsEnabledMessageCompanion.IsEnabledMessageCompanion);
        map.put("arguments", sqlCommandIsEnabledMessageCompanion.IsEnabledMessage);
        return map;
    }
}
