package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
public enum zzgw {
    DOUBLE(0, 1, zzhq.DOUBLE),
    FLOAT(1, 1, zzhq.FLOAT),
    INT64(2, 1, zzhq.LONG),
    UINT64(3, 1, zzhq.LONG),
    INT32(4, 1, zzhq.INT),
    FIXED64(5, 1, zzhq.LONG),
    FIXED32(6, 1, zzhq.INT),
    BOOL(7, 1, zzhq.BOOLEAN),
    STRING(8, 1, zzhq.STRING),
    MESSAGE(9, 1, zzhq.MESSAGE),
    BYTES(10, 1, zzhq.BYTE_STRING),
    UINT32(11, 1, zzhq.INT),
    ENUM(12, 1, zzhq.ENUM),
    SFIXED32(13, 1, zzhq.INT),
    SFIXED64(14, 1, zzhq.LONG),
    SINT32(15, 1, zzhq.INT),
    SINT64(16, 1, zzhq.LONG),
    GROUP(17, 1, zzhq.MESSAGE),
    DOUBLE_LIST(18, 2, zzhq.DOUBLE),
    FLOAT_LIST(19, 2, zzhq.FLOAT),
    INT64_LIST(20, 2, zzhq.LONG),
    UINT64_LIST(21, 2, zzhq.LONG),
    INT32_LIST(22, 2, zzhq.INT),
    FIXED64_LIST(23, 2, zzhq.LONG),
    FIXED32_LIST(24, 2, zzhq.INT),
    BOOL_LIST(25, 2, zzhq.BOOLEAN),
    STRING_LIST(26, 2, zzhq.STRING),
    MESSAGE_LIST(27, 2, zzhq.MESSAGE),
    BYTES_LIST(28, 2, zzhq.BYTE_STRING),
    UINT32_LIST(29, 2, zzhq.INT),
    ENUM_LIST(30, 2, zzhq.ENUM),
    SFIXED32_LIST(31, 2, zzhq.INT),
    SFIXED64_LIST(32, 2, zzhq.LONG),
    SINT32_LIST(33, 2, zzhq.INT),
    SINT64_LIST(34, 2, zzhq.LONG),
    DOUBLE_LIST_PACKED(35, 3, zzhq.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, zzhq.FLOAT),
    INT64_LIST_PACKED(37, 3, zzhq.LONG),
    UINT64_LIST_PACKED(38, 3, zzhq.LONG),
    INT32_LIST_PACKED(39, 3, zzhq.INT),
    FIXED64_LIST_PACKED(40, 3, zzhq.LONG),
    FIXED32_LIST_PACKED(41, 3, zzhq.INT),
    BOOL_LIST_PACKED(42, 3, zzhq.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, zzhq.INT),
    ENUM_LIST_PACKED(44, 3, zzhq.ENUM),
    SFIXED32_LIST_PACKED(45, 3, zzhq.INT),
    SFIXED64_LIST_PACKED(46, 3, zzhq.LONG),
    SINT32_LIST_PACKED(47, 3, zzhq.INT),
    SINT64_LIST_PACKED(48, 3, zzhq.LONG),
    GROUP_LIST(49, 2, zzhq.MESSAGE),
    MAP(50, 4, zzhq.VOID);

    private static final zzgw[] zzZ;
    private final zzhq zzab;
    private final int zzac;
    private final Class zzad;

    static {
        zzgw[] zzgwVarArrValues = values();
        zzZ = new zzgw[zzgwVarArrValues.length];
        for (zzgw zzgwVar : zzgwVarArrValues) {
            zzZ[zzgwVar.zzac] = zzgwVar;
        }
    }

    zzgw(int i, int i2, zzhq zzhqVar) {
        this.zzac = i;
        this.zzab = zzhqVar;
        int i3 = i2 - 1;
        if (i3 == 1) {
            this.zzad = zzhqVar.zza();
        } else if (i3 != 3) {
            this.zzad = null;
        } else {
            this.zzad = zzhqVar.zza();
        }
    }

    public final int zza() {
        return this.zzac;
    }
}
