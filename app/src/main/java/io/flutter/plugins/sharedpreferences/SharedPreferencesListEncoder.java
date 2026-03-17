package io.flutter.plugins.sharedpreferences;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface SharedPreferencesListEncoder {
    List<String> decode(String str);

    String encode(List<String> list);
}
