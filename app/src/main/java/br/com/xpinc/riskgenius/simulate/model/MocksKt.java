package br.com.xpinc.riskgenius.simulate.model;

import br.com.xp.push.summary.domain.model.PendingItem;
import com.dynatrace.android.agent.Global;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0010\"\u001a\u0010\u0001\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u001a\u0010\r\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0004\"\u001a\u0010\u000f\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "SIMULATE_OK", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "getSIMULATE_OK", "()Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "SIMULATE_OK_BILLION", "getSIMULATE_OK_BILLION", "SIMULATE_POLICY_LIMIT_EXCEEDED", "getSIMULATE_POLICY_LIMIT_EXCEEDED", "SIMULATE_PROFILE_MISMATCH_SHOULD_SIGN_TERM", "getSIMULATE_PROFILE_MISMATCH_SHOULD_SIGN_TERM", "SIMULATE_PROFILE_MISMATCH_NO_TERM_NEEDED", "getSIMULATE_PROFILE_MISMATCH_NO_TERM_NEEDED", "SIMULATE_NO_SUITABILITY_NO_BILLET_VALUE", "getSIMULATE_NO_SUITABILITY_NO_BILLET_VALUE", "SIMULATE_NO_SUITABILITY_WITH_BILLET_VALUE", "getSIMULATE_NO_SUITABILITY_WITH_BILLET_VALUE"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MocksKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final SimulateResultVO SIMULATE_NO_SUITABILITY_NO_BILLET_VALUE;
    private static final SimulateResultVO SIMULATE_NO_SUITABILITY_WITH_BILLET_VALUE;
    private static final SimulateResultVO SIMULATE_OK;
    private static final SimulateResultVO SIMULATE_OK_BILLION;
    private static final SimulateResultVO SIMULATE_POLICY_LIMIT_EXCEEDED;
    private static final SimulateResultVO SIMULATE_PROFILE_MISMATCH_NO_TERM_NEEDED;
    private static final SimulateResultVO SIMULATE_PROFILE_MISMATCH_SHOULD_SIGN_TERM;

    static {
        SimulateContentVO simulateContentVO = new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", false), new RiskOperationContentVO("5 pts", 5L), new RiskOperationContentVO("8 pts", 8L), new InvestorProfileVO(new InvestorProfileContentVO(10L, "10 pts", "Cauteloso", "dash"), new InvestorProfileContentVO(15L, "15 pts", "Agressivo", Constants.LINE)), null, null, new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco."));
        Double dValueOf = Double.valueOf(1000.0d);
        SIMULATE_OK = new SimulateResultVO("Ok", simulateContentVO, MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        SIMULATE_OK_BILLION = new SimulateResultVO("Ok", new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", false), new RiskOperationContentVO("5 pts", 5L), new RiskOperationContentVO("940 Tri pts", 940000000000000L), new InvestorProfileVO(new InvestorProfileContentVO(10L, "10 pts", "Cauteloso", "dash"), new InvestorProfileContentVO(15L, "15 pts", "Agressivo", Constants.LINE)), null, null, new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco.")), MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        SIMULATE_POLICY_LIMIT_EXCEEDED = new SimulateResultVO("PolicyLimitExceeded", new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", false), new RiskOperationContentVO("10 pts", 10L), new RiskOperationContentVO("22 pts", 22L), new InvestorProfileVO(new InvestorProfileContentVO(20L, "20 pts", "Estrategista", "dash"), new InvestorProfileContentVO(25L, "25 pts", "Moderado", Constants.LINE)), new TextContentVO("ic_md_alert_triangle_fill", "Você ultrapassou o limite da sua política", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco."), new TermContentVO("ic_md_summary", "Informativo", "Eu estou ciente que estou ultrapassando minha política de investimentos mas desejo continuar mesmo assim.", null), new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco.")), MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        SIMULATE_PROFILE_MISMATCH_SHOULD_SIGN_TERM = new SimulateResultVO("ProfileMismatch_ShouldSignTerm", new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", true), new RiskOperationContentVO("10 pts", 10L), new RiskOperationContentVO("40 pts", 40L), new InvestorProfileVO(new InvestorProfileContentVO(20L, "20 pts", "Estrategista", "dash"), new InvestorProfileContentVO(25L, "25 pts", "Moderado", Constants.LINE)), new TextContentVO("ic_md_alert_triangle_fill", "Perfil de investidor desenquadrado", "Recomendamos que você: Aplique até R$ 30.000,000 para estar enquadrado ou assine o termo de ciência de risco abaixo."), new TermContentVO("ic_md_summary", PendingItem.CATEGORY_TERM_STRING, "Prezado cliente, esta operação está em desacordo com o seu atual perfil de investidor (Moderado), ou seu questionário não está declarado. Caso conheça os riscos associados a este negócio e queira realizar esta operação (classe ou produto - ativo), selecione a opção abaixo, ou preencha novamente o questionário de perfil de investidor em Perfil > Perfil de investidor.", "Sim, desejo executar esta operação, ciente dos riscos envolvidos."), new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco.")), MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        SIMULATE_PROFILE_MISMATCH_NO_TERM_NEEDED = new SimulateResultVO("ProfileMismatch_NoTermNeeded", new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", false), new RiskOperationContentVO("10 pts", 10L), new RiskOperationContentVO("40 pts", 40L), new InvestorProfileVO(new InvestorProfileContentVO(20L, "20 pts", "Estrategista", "dash"), new InvestorProfileContentVO(25L, "25 pts", "Moderado", Constants.LINE)), null, new TermContentVO("ic_md_summary", "Informativo", "Prezado cliente, esta operação está em desacordo com o seu atual perfil de investidor (Moderado). Neste mês você já assinou o termo de ciência de risco dessa classe de produto (classe/ativo), que permite a realização da sua operação.", null), new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco.")), MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        SIMULATE_NO_SUITABILITY_NO_BILLET_VALUE = new SimulateResultVO("NoSuitability_NoBilletValue", new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", false), new RiskOperationContentVO("0 pts", 0L), new RiskOperationContentVO("0 pts", 0L), new InvestorProfileVO(new InvestorProfileContentVO(0L, Global.HYPHEN, "", ""), new InvestorProfileContentVO(0L, Global.HYPHEN, "", null)), null, new TermContentVO("ic_md_summary", "Informativo", "O seu questionário de perfil do investidor está desatualizado. Sugerimos que você preencha o questionário em ”Conta > Perfil do cliente”.", null), new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco.")), MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        SIMULATE_NO_SUITABILITY_WITH_BILLET_VALUE = new SimulateResultVO("NoSuitability_WithBilletValue", new SimulateContentVO(new BottomSheetContentVO("Risco na sua Carteira", false), new RiskOperationContentVO("10 pts", 10L), new RiskOperationContentVO("10 pts", 10L), new InvestorProfileVO(new InvestorProfileContentVO(0L, Global.HYPHEN, "", null), new InvestorProfileContentVO(0L, Global.HYPHEN, "", "")), null, new TermContentVO("ic_md_summary", "Term", "O seu questionário de perfil de investidor está desatualizado, por isso você pode estar desenquadrado do seu perfil. Você pode prosseguir com a operação se estiver ciente que você pode estar ultrapassando o limite ideal para o seu perfil ou preencher o questionário em Conta > Perfil do cliente.", "Sim, desejo executar esta operação, ciente dos riscos envolvidos."), new TextContentVO("ic_md_info_fill", "Ordem agendada", "Recomendamos que você diminua o valor aplicado para estar enquadrado ou siga com a operação com a ciência do risco.")), MapsKt.hashMapOf(TuplesKt.to("ticker", "LCI;BATATA;142563"), TuplesKt.to("termClass", null), TuplesKt.to("investedAmount", dValueOf)));
        int i = ColorUtilsCompanion + 59;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static final SimulateResultVO getSIMULATE_PROFILE_MISMATCH_SHOULD_SIGN_TERM() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SimulateResultVO simulateResultVO = SIMULATE_PROFILE_MISMATCH_SHOULD_SIGN_TERM;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return simulateResultVO;
    }

    public static final SimulateResultVO getSIMULATE_PROFILE_MISMATCH_NO_TERM_NEEDED() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SimulateResultVO simulateResultVO = SIMULATE_PROFILE_MISMATCH_NO_TERM_NEEDED;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return simulateResultVO;
    }

    public static final SimulateResultVO getSIMULATE_POLICY_LIMIT_EXCEEDED() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        SimulateResultVO simulateResultVO = SIMULATE_POLICY_LIMIT_EXCEEDED;
        int i4 = i3 + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return simulateResultVO;
    }

    public static final SimulateResultVO getSIMULATE_OK_BILLION() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SimulateResultVO simulateResultVO = SIMULATE_OK_BILLION;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return simulateResultVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final SimulateResultVO getSIMULATE_OK() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SimulateResultVO simulateResultVO = SIMULATE_OK;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return simulateResultVO;
    }

    public static final SimulateResultVO getSIMULATE_NO_SUITABILITY_WITH_BILLET_VALUE() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SimulateResultVO simulateResultVO = SIMULATE_NO_SUITABILITY_WITH_BILLET_VALUE;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return simulateResultVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final SimulateResultVO getSIMULATE_NO_SUITABILITY_NO_BILLET_VALUE() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SimulateResultVO simulateResultVO = SIMULATE_NO_SUITABILITY_NO_BILLET_VALUE;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return simulateResultVO;
    }
}
