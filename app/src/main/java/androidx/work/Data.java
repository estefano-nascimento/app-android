package androidx.work;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class Data {
    public static final Data ColorUtilsCompanion;
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("Data");
    public Map<String, Object> IsEnabledMessageCompanion;

    static {
        Data data = new Data((Map<String, ?>) new Builder().FlutterError);
        IsEnabledMessage(data);
        ColorUtilsCompanion = data;
    }

    Data() {
    }

    public Data(Data data) {
        this.IsEnabledMessageCompanion = new HashMap(data.IsEnabledMessageCompanion);
    }

    public Data(Map<String, ?> map) {
        this.IsEnabledMessageCompanion = new HashMap(map);
    }

    public static byte[] IsEnabledMessage(Data data) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeInt(data.IsEnabledMessageCompanion.size());
                    for (Map.Entry<String, Object> entry : data.IsEnabledMessageCompanion.entrySet()) {
                        objectOutputStream.writeUTF(entry.getKey());
                        objectOutputStream.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream.close();
                    } catch (IOException unused) {
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused2) {
                    }
                    if (byteArrayOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    return byteArrayOutputStream.toByteArray();
                } catch (IOException unused3) {
                    objectOutputStream2 = objectOutputStream;
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream2 != null) {
                        try {
                            objectOutputStream2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused5) {
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException unused6) {
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException unused7) {
                        throw th;
                    }
                }
            } catch (IOException unused8) {
            }
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream = objectOutputStream2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x002c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static androidx.work.Data IsEnabledMessageCompanion(byte[] r5) {
        /*
            int r0 = r5.length
            r1 = 10240(0x2800, float:1.4349E-41)
            if (r0 > r1) goto L4c
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r5)
            r5 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L36 java.lang.Throwable -> L40
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L36 java.lang.Throwable -> L40
            int r5 = r2.readInt()     // Catch: java.lang.Throwable -> L30 java.lang.Throwable -> L34
        L19:
            if (r5 <= 0) goto L29
            java.lang.String r3 = r2.readUTF()     // Catch: java.lang.Throwable -> L30 java.lang.Throwable -> L34
            java.lang.Object r4 = r2.readObject()     // Catch: java.lang.Throwable -> L30 java.lang.Throwable -> L34
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L30 java.lang.Throwable -> L34
            int r5 = r5 + (-1)
            goto L19
        L29:
            r2.close()     // Catch: java.io.IOException -> L2c
        L2c:
            r1.close()     // Catch: java.io.IOException -> L46
            goto L46
        L30:
            r5 = move-exception
            r0 = r5
            r5 = r2
            goto L37
        L34:
            r5 = r2
            goto L40
        L36:
            r0 = move-exception
        L37:
            if (r5 == 0) goto L3c
            r5.close()     // Catch: java.io.IOException -> L3c
        L3c:
            r1.close()     // Catch: java.io.IOException -> L3f
        L3f:
            throw r0
        L40:
            if (r5 == 0) goto L2c
            r5.close()     // Catch: java.io.IOException -> L2c
            goto L2c
        L46:
            androidx.work.Data r5 = new androidx.work.Data
            r5.<init>(r0)
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.Data.IsEnabledMessageCompanion(byte[]):androidx.work.Data");
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Data data = (Data) obj;
        Set<String> setKeySet = this.IsEnabledMessageCompanion.keySet();
        if (!setKeySet.equals(data.IsEnabledMessageCompanion.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.IsEnabledMessageCompanion.get(str);
            Object obj3 = data.IsEnabledMessageCompanion.get(str);
            if (obj2 == null || obj3 == null) {
                if (obj2 != obj3) {
                    return false;
                }
            } else {
                if ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) {
                    zEquals = Arrays.deepEquals((Object[]) obj2, (Object[]) obj3);
                } else {
                    zEquals = obj2.equals(obj3);
                }
                if (!zEquals) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.IsEnabledMessageCompanion.isEmpty()) {
            for (String str : this.IsEnabledMessageCompanion.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.IsEnabledMessageCompanion.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public static Boolean[] ColorUtils(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    public static Byte[] ColorUtils(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }

    public static Integer[] IsEnabledMessageCompanion(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    public static Long[] FlutterError(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    public static Float[] IsEnabledMessageCompanion(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    public static Double[] ColorUtilsCompanion(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }

    public static final class Builder {
        public Map<String, Object> FlutterError = new HashMap();

        public final Builder FlutterError(Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                IsEnabledMessage(entry.getKey(), entry.getValue());
            }
            return this;
        }

        private Builder IsEnabledMessage(String str, Object obj) {
            if (obj == null) {
                this.FlutterError.put(str, null);
            } else {
                Class<?> cls = obj.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    this.FlutterError.put(str, obj);
                } else if (cls == boolean[].class) {
                    this.FlutterError.put(str, Data.ColorUtils((boolean[]) obj));
                } else if (cls == byte[].class) {
                    this.FlutterError.put(str, Data.ColorUtils((byte[]) obj));
                } else if (cls == int[].class) {
                    this.FlutterError.put(str, Data.IsEnabledMessageCompanion((int[]) obj));
                } else if (cls == long[].class) {
                    this.FlutterError.put(str, Data.FlutterError((long[]) obj));
                } else if (cls == float[].class) {
                    this.FlutterError.put(str, Data.IsEnabledMessageCompanion((float[]) obj));
                } else if (cls == double[].class) {
                    this.FlutterError.put(str, Data.ColorUtilsCompanion((double[]) obj));
                } else {
                    throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
                }
            }
            return this;
        }
    }
}
