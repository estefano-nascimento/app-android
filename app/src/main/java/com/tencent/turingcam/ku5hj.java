package com.tencent.turingcam;

import android.util.JsonWriter;
import com.dynatrace.android.agent.Global;
import com.tencent.turingcam.F26wG;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes10.dex */
public class ku5hj {
    public static final /* synthetic */ int a = 0;

    static {
        new HashSet();
        new HashSet();
    }

    public static String a() {
        String strA = lkZFD.f.a("s_h");
        if (strA != null && !strA.isEmpty()) {
            HashSet<String> hashSet = new HashSet(Arrays.asList(strA.split(Global.SEMICOLON)));
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                for (String str : hashSet) {
                    jsonWriter.name(str);
                    F26wG.SkEpO skEpOB = jb1kT.b(str);
                    jsonWriter.beginObject();
                    jsonWriter.name("std");
                    jsonWriter.value(skEpOB.a);
                    jsonWriter.name("err");
                    jsonWriter.value(skEpOB.b);
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                return stringWriter.toString();
            } catch (IOException unused) {
            }
        }
        return "";
    }
}
