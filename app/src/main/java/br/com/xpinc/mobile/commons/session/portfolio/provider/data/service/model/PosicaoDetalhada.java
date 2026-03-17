package br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;", "", "", "PatrimonioTotal", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;", "Financeiro", "", "DataAtualizacao", "Investimentos", "<init>", "(DLbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;Ljava/lang/String;D)V", "component1", "()D", "component2", "()Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;", "component3", "()Ljava/lang/String;", "component4", "copy", "(DLbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;Ljava/lang/String;D)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getPatrimonioTotal", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/Financeiro;", "getFinanceiro", "Ljava/lang/String;", "getDataAtualizacao", "getInvestimentos"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PosicaoDetalhada {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String DataAtualizacao;
    private final Financeiro Financeiro;
    private final double Investimentos;
    private final double PatrimonioTotal;

    public PosicaoDetalhada(double d, Financeiro financeiro, String str, double d2) {
        Intrinsics.checkNotNullParameter(financeiro, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.PatrimonioTotal = d;
        this.Financeiro = financeiro;
        this.DataAtualizacao = str;
        this.Investimentos = d2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.PatrimonioTotal;
        Financeiro financeiro = this.Financeiro;
        String str = this.DataAtualizacao;
        double d2 = this.Investimentos;
        StringBuilder sb = new StringBuilder("PosicaoDetalhada(PatrimonioTotal=");
        sb.append(d);
        sb.append(", Financeiro=");
        sb.append(financeiro);
        sb.append(", DataAtualizacao=");
        sb.append(str);
        sb.append(", Investimentos=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 56 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? (((((UByte$$ExternalSyntheticBackport0.m(this.PatrimonioTotal) % 93) * this.Financeiro.hashCode()) >> 127) - this.DataAtualizacao.hashCode()) / 95) / UByte$$ExternalSyntheticBackport0.m(this.Investimentos) : (((((UByte$$ExternalSyntheticBackport0.m(this.PatrimonioTotal) * 31) + this.Financeiro.hashCode()) * 31) + this.DataAtualizacao.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.Investimentos);
    }

    public final double getPatrimonioTotal() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.PatrimonioTotal;
        int i4 = i2 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getInvestimentos() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.Investimentos;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Financeiro getFinanceiro() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Financeiro financeiro = this.Financeiro;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return financeiro;
    }

    public final String getDataAtualizacao() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.DataAtualizacao;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PosicaoDetalhada)) {
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        PosicaoDetalhada posicaoDetalhada = (PosicaoDetalhada) other;
        if (Double.compare(this.PatrimonioTotal, posicaoDetalhada.PatrimonioTotal) != 0) {
            int i3 = IsEnabledMessageCompanion + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.Financeiro, posicaoDetalhada.Financeiro)) {
            return false;
        }
        if (Intrinsics.areEqual(this.DataAtualizacao, posicaoDetalhada.DataAtualizacao)) {
            return Double.compare(this.Investimentos, posicaoDetalhada.Investimentos) == 0;
        }
        int i5 = ColorUtils;
        int i6 = i5 + 99;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 65;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PosicaoDetalhada copy(double PatrimonioTotal, Financeiro Financeiro, String DataAtualizacao, double Investimentos) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(Financeiro, "");
        Intrinsics.checkNotNullParameter(DataAtualizacao, "");
        PosicaoDetalhada posicaoDetalhada = new PosicaoDetalhada(PatrimonioTotal, Financeiro, DataAtualizacao, Investimentos);
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return posicaoDetalhada;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.Investimentos;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return d;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.DataAtualizacao;
        int i4 = i3 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Financeiro component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Financeiro financeiro = this.Financeiro;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return financeiro;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.PatrimonioTotal;
        int i4 = i3 + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public static /* synthetic */ PosicaoDetalhada copy$default(PosicaoDetalhada posicaoDetalhada, double d, Financeiro financeiro, String str, double d2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 123;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            d = posicaoDetalhada.PatrimonioTotal;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            financeiro = posicaoDetalhada.Financeiro;
        }
        Financeiro financeiro2 = financeiro;
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 37;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = posicaoDetalhada.DataAtualizacao;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 23;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            d2 = posicaoDetalhada.Investimentos;
        }
        return posicaoDetalhada.copy(d3, financeiro2, str2, d2);
    }
}
