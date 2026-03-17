package br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0016J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0016J¦\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b/\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b3\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b4\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b7\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b8\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b9\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b:\u0010\u0016R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b;\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b<\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b=\u0010\u0016R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b>\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00100\u001a\u0004\b?\u0010\u0016R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b@\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;", "", "", "ValorDisponivel", "ValorTotal", "ValorProjetadoTotal", "ValorProjetadoD3", "", "DataPosicaoD0", "DataPosicaoD1", "DataPosicaoD2", "DataPosicaoD3", "ValorResgatePendente", "ValorTermoLiquidar", "ValorProjetadoD1", "ValorProjetadoD2", "ValorAcaoDia", "ValorOpcaoDia", "ValorGarantia", "<init>", "(DDDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDD)V", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(DDDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDD)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getValorDisponivel", "getValorTotal", "getValorProjetadoTotal", "getValorProjetadoD3", "Ljava/lang/String;", "getDataPosicaoD0", "getDataPosicaoD1", "getDataPosicaoD2", "getDataPosicaoD3", "getValorResgatePendente", "getValorTermoLiquidar", "getValorProjetadoD1", "getValorProjetadoD2", "getValorAcaoDia", "getValorOpcaoDia", "getValorGarantia"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Financeiro {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String DataPosicaoD0;
    private final String DataPosicaoD1;
    private final String DataPosicaoD2;
    private final String DataPosicaoD3;
    private final double ValorAcaoDia;
    private final double ValorDisponivel;
    private final double ValorGarantia;
    private final double ValorOpcaoDia;
    private final double ValorProjetadoD1;
    private final double ValorProjetadoD2;
    private final double ValorProjetadoD3;
    private final double ValorProjetadoTotal;
    private final double ValorResgatePendente;
    private final double ValorTermoLiquidar;
    private final double ValorTotal;

    public Financeiro(double d, double d2, double d3, double d4, String str, String str2, String str3, String str4, double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.ValorDisponivel = d;
        this.ValorTotal = d2;
        this.ValorProjetadoTotal = d3;
        this.ValorProjetadoD3 = d4;
        this.DataPosicaoD0 = str;
        this.DataPosicaoD1 = str2;
        this.DataPosicaoD2 = str3;
        this.DataPosicaoD3 = str4;
        this.ValorResgatePendente = d5;
        this.ValorTermoLiquidar = d6;
        this.ValorProjetadoD1 = d7;
        this.ValorProjetadoD2 = d8;
        this.ValorAcaoDia = d9;
        this.ValorOpcaoDia = d10;
        this.ValorGarantia = d11;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.ValorDisponivel;
        double d2 = this.ValorTotal;
        double d3 = this.ValorProjetadoTotal;
        double d4 = this.ValorProjetadoD3;
        String str = this.DataPosicaoD0;
        String str2 = this.DataPosicaoD1;
        String str3 = this.DataPosicaoD2;
        String str4 = this.DataPosicaoD3;
        double d5 = this.ValorResgatePendente;
        double d6 = this.ValorTermoLiquidar;
        double d7 = this.ValorProjetadoD1;
        double d8 = this.ValorProjetadoD2;
        double d9 = this.ValorAcaoDia;
        double d10 = this.ValorOpcaoDia;
        double d11 = this.ValorGarantia;
        StringBuilder sb = new StringBuilder("Financeiro(ValorDisponivel=");
        sb.append(d);
        sb.append(", ValorTotal=");
        sb.append(d2);
        sb.append(", ValorProjetadoTotal=");
        sb.append(d3);
        sb.append(", ValorProjetadoD3=");
        sb.append(d4);
        sb.append(", DataPosicaoD0=");
        sb.append(str);
        sb.append(", DataPosicaoD1=");
        sb.append(str2);
        sb.append(", DataPosicaoD2=");
        sb.append(str3);
        sb.append(", DataPosicaoD3=");
        sb.append(str4);
        sb.append(", ValorResgatePendente=");
        sb.append(d5);
        sb.append(", ValorTermoLiquidar=");
        sb.append(d6);
        sb.append(", ValorProjetadoD1=");
        sb.append(d7);
        sb.append(", ValorProjetadoD2=");
        sb.append(d8);
        sb.append(", ValorAcaoDia=");
        sb.append(d9);
        sb.append(", ValorOpcaoDia=");
        sb.append(d10);
        sb.append(", ValorGarantia=");
        sb.append(d11);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((((((((((((((((((UByte$$ExternalSyntheticBackport0.m(this.ValorDisponivel) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorTotal)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorProjetadoTotal)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorProjetadoD3)) * 31) + this.DataPosicaoD0.hashCode()) * 31) + this.DataPosicaoD1.hashCode()) * 31) + this.DataPosicaoD2.hashCode()) * 31) + this.DataPosicaoD3.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorResgatePendente)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorTermoLiquidar)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorProjetadoD1)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorProjetadoD2)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorAcaoDia)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorOpcaoDia)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ValorGarantia);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getValorTotal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ValorTotal;
        }
        throw null;
    }

    public final double getValorTermoLiquidar() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.ValorTermoLiquidar;
        int i4 = i3 + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getValorResgatePendente() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.ValorResgatePendente;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getValorProjetadoTotal() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.ValorProjetadoTotal;
        if (i4 == 0) {
            int i5 = 18 / 0;
        }
        int i6 = i3 + 21;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getValorProjetadoD3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.ValorProjetadoD3;
        if (i4 != 0) {
            int i5 = 83 / 0;
        }
        int i6 = i3 + 123;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getValorProjetadoD2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.ValorProjetadoD2;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double getValorProjetadoD1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.ValorProjetadoD1;
        if (i4 != 0) {
            int i5 = 35 / 0;
        }
        int i6 = i3 + 47;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double getValorOpcaoDia() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ValorOpcaoDia;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getValorGarantia() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.ValorGarantia;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getValorDisponivel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.ValorDisponivel;
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getValorAcaoDia() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ValorAcaoDia;
        }
        int i3 = 96 / 0;
        return this.ValorAcaoDia;
    }

    public final String getDataPosicaoD3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.DataPosicaoD3;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDataPosicaoD2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.DataPosicaoD2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDataPosicaoD1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.DataPosicaoD1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDataPosicaoD0() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.DataPosicaoD0;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Financeiro)) {
            int i5 = i2 + 119;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        Financeiro financeiro = (Financeiro) other;
        if (Double.compare(this.ValorDisponivel, financeiro.ValorDisponivel) != 0) {
            return false;
        }
        if (Double.compare(this.ValorTotal, financeiro.ValorTotal) != 0) {
            int i6 = IsEnabledMessageCompanion + 57;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.ValorProjetadoTotal, financeiro.ValorProjetadoTotal) != 0 || Double.compare(this.ValorProjetadoD3, financeiro.ValorProjetadoD3) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.DataPosicaoD0, financeiro.DataPosicaoD0)) {
            int i8 = IsEnabledMessageCompanion + 67;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.DataPosicaoD1, financeiro.DataPosicaoD1) || (!Intrinsics.areEqual(this.DataPosicaoD2, financeiro.DataPosicaoD2))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.DataPosicaoD3, financeiro.DataPosicaoD3)) {
            int i9 = IsEnabledMessageCompanion + 99;
            ColorUtils = i9 % 128;
            return i9 % 2 != 0;
        }
        if (Double.compare(this.ValorResgatePendente, financeiro.ValorResgatePendente) != 0) {
            int i10 = IsEnabledMessageCompanion + 59;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Double.compare(this.ValorTermoLiquidar, financeiro.ValorTermoLiquidar) == 0) {
            if (Double.compare(this.ValorProjetadoD1, financeiro.ValorProjetadoD1) != 0) {
                return false;
            }
            if (Double.compare(this.ValorProjetadoD2, financeiro.ValorProjetadoD2) == 0) {
                return Double.compare(this.ValorAcaoDia, financeiro.ValorAcaoDia) == 0 && Double.compare(this.ValorOpcaoDia, financeiro.ValorOpcaoDia) == 0 && Double.compare(this.ValorGarantia, financeiro.ValorGarantia) == 0;
            }
            int i12 = ColorUtils + 31;
            IsEnabledMessageCompanion = i12 % 128;
            return i12 % 2 == 0;
        }
        int i13 = ColorUtils;
        int i14 = i13 + 23;
        IsEnabledMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        int i16 = i13 + 109;
        IsEnabledMessageCompanion = i16 % 128;
        if (i16 % 2 == 0) {
            int i17 = 94 / 0;
        }
        return false;
    }

    public final Financeiro copy(double ValorDisponivel, double ValorTotal, double ValorProjetadoTotal, double ValorProjetadoD3, String DataPosicaoD0, String DataPosicaoD1, String DataPosicaoD2, String DataPosicaoD3, double ValorResgatePendente, double ValorTermoLiquidar, double ValorProjetadoD1, double ValorProjetadoD2, double ValorAcaoDia, double ValorOpcaoDia, double ValorGarantia) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(DataPosicaoD0, "");
        Intrinsics.checkNotNullParameter(DataPosicaoD1, "");
        Intrinsics.checkNotNullParameter(DataPosicaoD2, "");
        Intrinsics.checkNotNullParameter(DataPosicaoD3, "");
        Financeiro financeiro = new Financeiro(ValorDisponivel, ValorTotal, ValorProjetadoTotal, ValorProjetadoD3, DataPosicaoD0, DataPosicaoD1, DataPosicaoD2, DataPosicaoD3, ValorResgatePendente, ValorTermoLiquidar, ValorProjetadoD1, ValorProjetadoD2, ValorAcaoDia, ValorOpcaoDia, ValorGarantia);
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return financeiro;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ValorResgatePendente;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.DataPosicaoD3;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.DataPosicaoD2;
        }
        throw null;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.DataPosicaoD1;
            int i4 = 44 / 0;
        } else {
            str = this.DataPosicaoD1;
        }
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.DataPosicaoD0;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ValorProjetadoD3;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.ValorProjetadoTotal;
        int i4 = i3 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.ValorTotal;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component15() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.ValorGarantia;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component14() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ValorOpcaoDia;
        }
        int i3 = 59 / 0;
        return this.ValorOpcaoDia;
    }

    public final double component13() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ValorAcaoDia;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ValorProjetadoD2;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.ValorProjetadoD1;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ValorTermoLiquidar;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ValorDisponivel;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ Financeiro copy$default(Financeiro financeiro, double d, double d2, double d3, double d4, String str, String str2, String str3, String str4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, int i, Object obj) {
        double d12;
        String str5;
        String str6;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        int i2 = 2 % 2;
        double d19 = (i & 1) != 0 ? financeiro.ValorDisponivel : d;
        if ((i & 2) != 0) {
            d12 = financeiro.ValorTotal;
            int i3 = IsEnabledMessageCompanion + 93;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            d12 = d2;
        }
        double d20 = (i & 4) != 0 ? financeiro.ValorProjetadoTotal : d3;
        double d21 = (i & 8) != 0 ? financeiro.ValorProjetadoD3 : d4;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str5 = financeiro.DataPosicaoD0;
        } else {
            str5 = str;
        }
        String str7 = (i & 32) != 0 ? financeiro.DataPosicaoD1 : str2;
        String str8 = (i & 64) != 0 ? financeiro.DataPosicaoD2 : str3;
        if ((i & 128) != 0) {
            int i7 = ColorUtils + 61;
            int i8 = i7 % 128;
            IsEnabledMessageCompanion = i8;
            if (i7 % 2 == 0) {
                String str9 = financeiro.DataPosicaoD3;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str6 = financeiro.DataPosicaoD3;
            int i9 = i8 + 95;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        } else {
            str6 = str4;
        }
        String str10 = str6;
        double d22 = (i & 256) != 0 ? financeiro.ValorResgatePendente : d5;
        double d23 = (i & 512) != 0 ? financeiro.ValorTermoLiquidar : d6;
        if ((i & 1024) != 0) {
            int i11 = IsEnabledMessageCompanion + 77;
            d13 = d23;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                double d24 = financeiro.ValorProjetadoD1;
                throw null;
            }
            d14 = financeiro.ValorProjetadoD1;
        } else {
            d13 = d23;
            d14 = d7;
        }
        if ((i & 2048) != 0) {
            int i12 = IsEnabledMessageCompanion + 89;
            d15 = d14;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            d16 = financeiro.ValorProjetadoD2;
        } else {
            d15 = d14;
            d16 = d8;
        }
        double d25 = d16;
        double d26 = (i & 4096) != 0 ? financeiro.ValorAcaoDia : d9;
        if ((i & 8192) != 0) {
            int i14 = ColorUtils + 15;
            d17 = d26;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                double d27 = financeiro.ValorOpcaoDia;
                throw null;
            }
            d18 = financeiro.ValorOpcaoDia;
        } else {
            d17 = d26;
            d18 = d10;
        }
        return financeiro.copy(d19, d12, d20, d21, str5, str7, str8, str10, d22, d13, d15, d25, d17, d18, (i & 16384) != 0 ? financeiro.ValorGarantia : d11);
    }
}
