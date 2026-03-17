package org.checkerframework.checker.i18nformatter.qual;

import java.util.Date;
import java.util.StringJoiner;
import x.e3$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes11.dex */
public enum I18nConversionCategory {
    UNUSED(null, null),
    GENERAL(null, null),
    DATE(new Class[]{Date.class, Number.class}, new String[]{"date", "time"}),
    NUMBER(new Class[]{Number.class}, new String[]{"number", "choice"});

    private static final I18nConversionCategory[] Messages_gKt;
    private static final I18nConversionCategory[] WakelockPlusApi;
    public final String[] FlutterError;
    public final Class<?>[] ToggleMessage;

    static {
        I18nConversionCategory i18nConversionCategory = DATE;
        I18nConversionCategory i18nConversionCategory2 = NUMBER;
        Messages_gKt = new I18nConversionCategory[]{i18nConversionCategory, i18nConversionCategory2};
        WakelockPlusApi = new I18nConversionCategory[]{i18nConversionCategory, i18nConversionCategory2};
    }

    I18nConversionCategory(Class[] clsArr, String[] strArr) {
        this.ToggleMessage = clsArr;
        this.FlutterError = strArr;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder(name());
        if (this.ToggleMessage == null) {
            sb.append(" conversion category (all types)");
        } else {
            StringJoiner stringJoinerQW_ = e3$$ExternalSyntheticApiModelOutline0.qW_(", ", " conversion category (one of: ", ")");
            for (Class<?> cls : this.ToggleMessage) {
                stringJoinerQW_.add(cls.getCanonicalName());
            }
            sb.append(stringJoinerQW_);
        }
        return sb.toString();
    }
}
