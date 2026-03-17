package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.controller.model.AntifraudInputData;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactory;", "", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "TData", "TResult", "p0", "Lbr/com/xpinc/antifraud/common/UseCase;", "ColorUtilsCompanion", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;)Lbr/com/xpinc/antifraud/common/UseCase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntifraudUseCaseFactory {
    <TData extends AntifraudInputData, TResult> UseCase<TData, TResult> ColorUtilsCompanion(TData p0);
}
