package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.Otp;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/antifraud/controller/OTPController;", "", "Lkotlin/Function1;", "Lbr/com/xpinc/antifraud/Otp;", "", "p0", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lio/reactivex/Single;", "FlutterError", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OTPController {
    Single<Otp> ColorUtilsCompanion(Function1<? super Otp, Unit> p0);

    Single<Otp> FlutterError();
}
