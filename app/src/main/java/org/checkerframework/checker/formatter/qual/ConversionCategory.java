package org.checkerframework.checker.formatter.qual;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringJoiner;
import org.checkerframework.dataflow.qual.Pure;
import x.e3$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes11.dex */
public enum ConversionCategory {
    GENERAL("bBhHsS", null),
    CHAR("cC", Character.class, Byte.class, Short.class, Integer.class),
    INT("doxX", Byte.class, Short.class, Integer.class, Long.class, BigInteger.class),
    FLOAT("eEfgGaA", Float.class, Double.class, BigDecimal.class),
    TIME("tT", Long.class, Calendar.class, Date.class),
    CHAR_AND_INT(null, Byte.class, Short.class, Integer.class),
    INT_AND_TIME(null, Long.class),
    NULL(null, new Class[0]),
    UNUSED(null, null);

    private static final ConversionCategory[] ArtificialStackFrames;
    private static final ConversionCategory[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final ConversionCategory[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final String ToggleMessageCompanion;
    public final Class<?>[] WakelockPlusApiCompanioncodec2;

    static {
        ConversionCategory conversionCategory = GENERAL;
        ConversionCategory conversionCategory2 = CHAR;
        ConversionCategory conversionCategory3 = INT;
        ConversionCategory conversionCategory4 = FLOAT;
        ConversionCategory conversionCategory5 = TIME;
        ConversionCategory conversionCategory6 = CHAR_AND_INT;
        ConversionCategory conversionCategory7 = INT_AND_TIME;
        ConversionCategory conversionCategory8 = NULL;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = new ConversionCategory[]{conversionCategory, conversionCategory2, conversionCategory3, conversionCategory4, conversionCategory5};
        WakelockPlusApiCompanionExternalSyntheticLambda1 = new ConversionCategory[]{conversionCategory2, conversionCategory3, conversionCategory4, conversionCategory5, conversionCategory6, conversionCategory7, conversionCategory8};
        ArtificialStackFrames = new ConversionCategory[]{conversionCategory8, conversionCategory6, conversionCategory7, conversionCategory2, conversionCategory3, conversionCategory4, conversionCategory5};
    }

    ConversionCategory(String str, Class... clsArr) {
        Class cls;
        this.ToggleMessageCompanion = str;
        if (clsArr == null) {
            this.WakelockPlusApiCompanioncodec2 = clsArr;
            return;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        int length = clsArr.length;
        for (int i = 0; i < length; i++) {
            Class cls2 = clsArr[i];
            arrayList.add(cls2);
            if (cls2 == Byte.class) {
                cls = Byte.TYPE;
            } else if (cls2 == Character.class) {
                cls = Character.TYPE;
            } else if (cls2 == Short.class) {
                cls = Short.TYPE;
            } else if (cls2 == Integer.class) {
                cls = Integer.TYPE;
            } else if (cls2 == Long.class) {
                cls = Long.TYPE;
            } else if (cls2 == Float.class) {
                cls = Float.TYPE;
            } else if (cls2 == Double.class) {
                cls = Double.TYPE;
            } else {
                cls = cls2 == Boolean.class ? Boolean.TYPE : null;
            }
            if (cls != null) {
                arrayList.add(cls);
            }
        }
        this.WakelockPlusApiCompanioncodec2 = (Class[]) arrayList.toArray(new Class[arrayList.size()]);
    }

    @Override // java.lang.Enum
    @Pure
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name());
        sb.append(" conversion category");
        Class<?>[] clsArr = this.WakelockPlusApiCompanioncodec2;
        if (clsArr == null || clsArr.length == 0) {
            return sb.toString();
        }
        StringJoiner stringJoinerQW_ = e3$$ExternalSyntheticApiModelOutline0.qW_(", ", "(one of: ", ")");
        for (Class<?> cls : this.WakelockPlusApiCompanioncodec2) {
            stringJoinerQW_.add(cls.getSimpleName());
        }
        sb.append(" ");
        sb.append(stringJoinerQW_);
        return sb.toString();
    }
}
