package br.com.topaz.heartbeat.wrapper;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EmulatorDetectionWrapper {
    private static native void function978(List<String> list);

    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        function978(arrayList);
        return arrayList;
    }
}
