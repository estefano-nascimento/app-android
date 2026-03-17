package br.com.topaz.w;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements ExclusionStrategy {
    private List<String> a;
    private int b;

    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> cls) {
        return false;
    }

    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes fieldAttributes) {
        if (this.a.contains(fieldAttributes.getName()) && this.b == 2) {
            return true;
        }
        return !this.a.contains(fieldAttributes.getName()) && this.b == 1;
    }

    public e(List<String> list, int i) {
        this.a = list;
        this.b = i;
    }
}
