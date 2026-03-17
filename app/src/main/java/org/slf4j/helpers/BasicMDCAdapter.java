package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes11.dex */
public class BasicMDCAdapter implements MDCAdapter {
    private InheritableThreadLocal<Map<String, String>> IsEnabledMessage = new InheritableThreadLocal<Map<String, String>>() { // from class: org.slf4j.helpers.BasicMDCAdapter.1
        @Override // java.lang.InheritableThreadLocal
        protected /* synthetic */ Map<String, String> childValue(Map<String, String> map) {
            Map<String, String> map2 = map;
            if (map2 == null) {
                return null;
            }
            return new HashMap(map2);
        }
    };

    @Override // org.slf4j.spi.MDCAdapter
    public final void ColorUtilsCompanion(String str) {
        Map<String, String> map = this.IsEnabledMessage.get();
        if (map != null) {
            map.remove(str);
        }
    }
}
