package io.reactivex.rxkotlin;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.Observable;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.BiFunction;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJl\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u001a\b\u0004\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\rH\u0087\b¢\u0006\u0004\b\n\u0010\u000fJo\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00120\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u0013J\u008a\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062 \b\u0004\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0014H\u0087\b¢\u0006\u0004\b\n\u0010\u0015J¨\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00040\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062&\b\u0004\u0010\u000e\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0018H\u0087\b¢\u0006\u0004\b\n\u0010\u0019JÆ\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00050\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062,\b\u0004\u0010\u000e\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u001cH\u0087\b¢\u0006\u0004\b\n\u0010\u001dJä\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00060\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u000622\b\u0004\u0010\u000e\u001a,\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u00060 H\u0087\b¢\u0006\u0004\b\n\u0010!J\u0082\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00070\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\"*\u00020\u0001\"\b\b\u0007\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00060\u000628\b\u0004\u0010\u000e\u001a2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070$H\u0087\b¢\u0006\u0004\b\n\u0010%J \u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00028\b0\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\"*\u00020\u0001\"\b\b\u0007\u0010&*\u00020\u0001\"\b\b\b\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00060\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00070\u00062>\b\u0004\u0010\u000e\u001a8\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b0(H\u0087\b¢\u0006\u0004\b\n\u0010)J¾\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00028\t0\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\"*\u00020\u0001\"\b\b\u0007\u0010&*\u00020\u0001\"\b\b\b\u0010**\u00020\u0001\"\b\b\t\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00060\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00070\u00062\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\b0\u00062D\b\u0004\u0010\u000e\u001a>\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b\u0012\u0004\u0012\u00028\t0,H\u0087\b¢\u0006\u0004\b\n\u0010-JQ\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0007¢\u0006\u0004\b.\u0010\u000bJl\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u001a\b\u0004\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\rH\u0087\b¢\u0006\u0004\b.\u0010\u000fJo\u0010.\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00120\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006H\u0007¢\u0006\u0004\b.\u0010\u0013J\u008a\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062 \b\u0004\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0014H\u0087\b¢\u0006\u0004\b.\u0010\u0015J¨\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00040\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062&\b\u0004\u0010\u000e\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0018H\u0087\b¢\u0006\u0004\b.\u0010\u0019JÆ\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00050\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062,\b\u0004\u0010\u000e\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u001cH\u0087\b¢\u0006\u0004\b.\u0010\u001dJä\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00060\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u000622\b\u0004\u0010\u000e\u001a,\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u00060 H\u0087\b¢\u0006\u0004\b.\u0010!J\u0082\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00070\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\"*\u00020\u0001\"\b\b\u0007\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00060\u000628\b\u0004\u0010\u000e\u001a2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070$H\u0087\b¢\u0006\u0004\b.\u0010%J \u0002\u0010.\u001a\b\u0012\u0004\u0012\u00028\b0\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\"*\u00020\u0001\"\b\b\u0007\u0010&*\u00020\u0001\"\b\b\b\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00060\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00070\u00062>\b\u0004\u0010\u000e\u001a8\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b0(H\u0087\b¢\u0006\u0004\b.\u0010)J¾\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00028\t0\u0006\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0010*\u00020\u0001\"\b\b\u0003\u0010\u0016*\u00020\u0001\"\b\b\u0004\u0010\u001a*\u00020\u0001\"\b\b\u0005\u0010\u001e*\u00020\u0001\"\b\b\u0006\u0010\"*\u00020\u0001\"\b\b\u0007\u0010&*\u00020\u0001\"\b\b\b\u0010**\u00020\u0001\"\b\b\t\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00040\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00060\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00070\u00062\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\b0\u00062D\b\u0004\u0010\u000e\u001a>\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b\u0012\u0004\u0012\u00028\t0,H\u0087\b¢\u0006\u0004\b.\u0010-"}, d2 = {"Lio/reactivex/rxkotlin/Observables;", "", "<init>", "()V", "T1", "T2", "Lio/reactivex/Observable;", "source1", "source2", "Lkotlin/Pair;", "combineLatest", "(Lio/reactivex/Observable;Lio/reactivex/Observable;)Lio/reactivex/Observable;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function2;", "combineFunction", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function2;)Lio/reactivex/Observable;", "T3", "source3", "Lkotlin/Triple;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;)Lio/reactivex/Observable;", "Lkotlin/Function3;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function3;)Lio/reactivex/Observable;", "T4", "source4", "Lkotlin/Function4;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function4;)Lio/reactivex/Observable;", "T5", "source5", "Lkotlin/Function5;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function5;)Lio/reactivex/Observable;", "T6", "source6", "Lkotlin/Function6;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function6;)Lio/reactivex/Observable;", "T7", "source7", "Lkotlin/Function7;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function7;)Lio/reactivex/Observable;", "T8", "source8", "Lkotlin/Function8;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function8;)Lio/reactivex/Observable;", "T9", "source9", "Lkotlin/Function9;", "(Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lio/reactivex/Observable;Lkotlin/jvm/functions/Function9;)Lio/reactivex/Observable;", "zip"}, k = 1, mv = {2, 2, 0})
public final class Observables {
    public static final Observables INSTANCE = new Observables();

    private Observables() {
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, final Function2<? super T1, ? super T2, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, new BiFunction<T1, T2, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.1
            @Override // io.reactivex.functions.BiFunction
            public final R apply(T1 t1, T2 t2) {
                return (R) combineFunction.invoke(t1, t2);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2> Observable<Pair<T1, T2>> combineLatest(Observable<T1> source1, Observable<T2> source2) {
        Observable<Pair<T1, T2>> observableCombineLatest = Observable.combineLatest(source1, source2, new BiFunction<T1, T2, Pair<? extends T1, ? extends T2>>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.2
            @Override // io.reactivex.functions.BiFunction
            public final Pair<T1, T2> apply(T1 t1, T2 t2) {
                return TuplesKt.to(t1, t2);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, final Function3<? super T1, ? super T2, ? super T3, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, new io.reactivex.functions.Function3<T1, T2, T3, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.3
            @Override // io.reactivex.functions.Function3
            public final R apply(T1 t1, T2 t2, T3 t3) {
                return (R) combineFunction.invoke(t1, t2, t3);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3> Observable<Triple<T1, T2, T3>> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3) {
        Observable<Triple<T1, T2, T3>> observableCombineLatest = Observable.combineLatest(source1, source2, source3, new io.reactivex.functions.Function3<T1, T2, T3, Triple<? extends T1, ? extends T2, ? extends T3>>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.4
            @Override // io.reactivex.functions.Function3
            public final Triple<T1, T2, T3> apply(T1 t1, T2 t2, T3 t3) {
                return new Triple<>(t1, t2, t3);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, source4, new io.reactivex.functions.Function4<T1, T2, T3, T4, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.5
            @Override // io.reactivex.functions.Function4
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4) {
                return (R) combineFunction.invoke(t1, t2, t3, t4);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, source4, source5, new io.reactivex.functions.Function5<T1, T2, T3, T4, T5, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.6
            @Override // io.reactivex.functions.Function5
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, source4, source5, source6, new io.reactivex.functions.Function6<T1, T2, T3, T4, T5, T6, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.7
            @Override // io.reactivex.functions.Function6
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, Observable<T7> source7, final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, source4, source5, source6, source7, new io.reactivex.functions.Function7<T1, T2, T3, T4, T5, T6, T7, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.8
            @Override // io.reactivex.functions.Function7
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6, t7);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, Observable<T7> source7, Observable<T8> source8, final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, source4, source5, source6, source7, source8, new io.reactivex.functions.Function8<T1, T2, T3, T4, T5, T6, T7, T8, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.9
            @Override // io.reactivex.functions.Function8
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7, T8 t8) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6, t7, t8);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> combineLatest(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, Observable<T7> source7, Observable<T8> source8, Observable<T9> source9, final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> combineFunction) {
        Observable<R> observableCombineLatest = Observable.combineLatest(source1, source2, source3, source4, source5, source6, source7, source8, source9, new io.reactivex.functions.Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R>() { // from class: io.reactivex.rxkotlin.Observables.combineLatest.10
            @Override // io.reactivex.functions.Function9
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7, T8 t8, T9 t9) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6, t7, t8, t9);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, final Function2<? super T1, ? super T2, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, new BiFunction<T1, T2, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.1
            @Override // io.reactivex.functions.BiFunction
            public final R apply(T1 t1, T2 t2) {
                return (R) combineFunction.invoke(t1, t2);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2> Observable<Pair<T1, T2>> zip(Observable<T1> source1, Observable<T2> source2) {
        Observable<Pair<T1, T2>> observableZip = Observable.zip(source1, source2, new BiFunction<T1, T2, Pair<? extends T1, ? extends T2>>() { // from class: io.reactivex.rxkotlin.Observables.zip.2
            @Override // io.reactivex.functions.BiFunction
            public final Pair<T1, T2> apply(T1 t1, T2 t2) {
                return TuplesKt.to(t1, t2);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, final Function3<? super T1, ? super T2, ? super T3, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, new io.reactivex.functions.Function3<T1, T2, T3, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.3
            @Override // io.reactivex.functions.Function3
            public final R apply(T1 t1, T2 t2, T3 t3) {
                return (R) combineFunction.invoke(t1, t2, t3);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3> Observable<Triple<T1, T2, T3>> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3) {
        Observable<Triple<T1, T2, T3>> observableZip = Observable.zip(source1, source2, source3, new io.reactivex.functions.Function3<T1, T2, T3, Triple<? extends T1, ? extends T2, ? extends T3>>() { // from class: io.reactivex.rxkotlin.Observables.zip.4
            @Override // io.reactivex.functions.Function3
            public final Triple<T1, T2, T3> apply(T1 t1, T2 t2, T3 t3) {
                return new Triple<>(t1, t2, t3);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, source4, new io.reactivex.functions.Function4<T1, T2, T3, T4, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.5
            @Override // io.reactivex.functions.Function4
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4) {
                return (R) combineFunction.invoke(t1, t2, t3, t4);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, source4, source5, new io.reactivex.functions.Function5<T1, T2, T3, T4, T5, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.6
            @Override // io.reactivex.functions.Function5
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, source4, source5, source6, new io.reactivex.functions.Function6<T1, T2, T3, T4, T5, T6, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.7
            @Override // io.reactivex.functions.Function6
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, Observable<T7> source7, final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, source4, source5, source6, source7, new io.reactivex.functions.Function7<T1, T2, T3, T4, T5, T6, T7, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.8
            @Override // io.reactivex.functions.Function7
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6, t7);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, Observable<T7> source7, Observable<T8> source8, final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, source4, source5, source6, source7, source8, new io.reactivex.functions.Function8<T1, T2, T3, T4, T5, T6, T7, T8, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.9
            @Override // io.reactivex.functions.Function8
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7, T8 t8) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6, t7, t8);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> zip(Observable<T1> source1, Observable<T2> source2, Observable<T3> source3, Observable<T4> source4, Observable<T5> source5, Observable<T6> source6, Observable<T7> source7, Observable<T8> source8, Observable<T9> source9, final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> combineFunction) {
        Observable<R> observableZip = Observable.zip(source1, source2, source3, source4, source5, source6, source7, source8, source9, new io.reactivex.functions.Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R>() { // from class: io.reactivex.rxkotlin.Observables.zip.10
            @Override // io.reactivex.functions.Function9
            public final R apply(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7, T8 t8, T9 t9) {
                return (R) combineFunction.invoke(t1, t2, t3, t4, t5, t6, t7, t8, t9);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }
}
