package io.jsonwebtoken.orgjson.io;

import io.jsonwebtoken.io.Serializer;
import io.jsonwebtoken.lang.Classes;

/* JADX INFO: loaded from: classes10.dex */
public class OrgJsonSerializer<T> implements Serializer<T> {
    private static final Class[] ColorUtilsCompanion = {Object.class};
    private static final Class IsEnabledMessageCompanion;

    static {
        IsEnabledMessageCompanion = Classes.FlutterError("org.json.JSONString") ? Classes.ColorUtils("org.json.JSONString") : null;
    }
}
