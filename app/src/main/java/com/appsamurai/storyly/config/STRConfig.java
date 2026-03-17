package com.appsamurai.storyly.config;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.StorylyLayoutDirection;
import com.appsamurai.storyly.config.StorylyNetworkConfig;
import com.appsamurai.storyly.config.StorylyProductConfig;
import com.appsamurai.storyly.config.StorylyShareConfig;
import com.appsamurai.storyly.config.styling.story.StorylyStoryStyling;
import com.appsamurai.storyly.config.styling.story.a;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.managers.processing.f;
import com.appsamurai.storyly.log.StorylyLogLevel;
import com.appsamurai.storyly.util.r;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u0001:\u0001hB\u0015\b\u0004\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0010¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\nR$\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u000107068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b8\u00109R(\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060:068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u00109R\"\u0010=\u001a\u00020<8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u0004\u0018\u00010\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bC\u00102\u001a\u0004\bD\u00104\"\u0004\bE\u0010\nR$\u0010F\u001a\u0004\u0018\u00010\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bF\u00102\u001a\u0004\bG\u00104\"\u0004\bH\u0010\nR$\u0010I\u001a\u0004\u0018\u00010\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bI\u00102\u001a\u0004\bJ\u00104\"\u0004\bK\u0010\nR$\u0010M\u001a\u0004\u0018\u00010L8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\u0007\u001a\u00020\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\bS\u00104\"\u0004\bT\u0010\nR0\u0010W\u001a\u0010\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\b\u0018\u00010U8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R4\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001072\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR<\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060:2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060:8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010d\"\u0004\be\u0010f"}, d2 = {"Lcom/appsamurai/storyly/config/STRConfig;", "", "Lcom/appsamurai/storyly/config/STRConfig$Builder;", "builder", "<init>", "(Lcom/appsamurai/storyly/config/STRConfig$Builder;)V", "", "framework", "", "setFramework", "(Ljava/lang/String;)V", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "getOrientation$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupListOrientation;", "Lcom/appsamurai/storyly/config/styling/story/a;", "story", "Lcom/appsamurai/storyly/config/styling/story/a;", "getStory$storyly_release", "()Lcom/appsamurai/storyly/config/styling/story/a;", "setStory$storyly_release", "(Lcom/appsamurai/storyly/config/styling/story/a;)V", "Lcom/appsamurai/storyly/config/StorylyProductConfig;", "product", "Lcom/appsamurai/storyly/config/StorylyProductConfig;", "getProduct$storyly_release", "()Lcom/appsamurai/storyly/config/StorylyProductConfig;", "setProduct$storyly_release", "(Lcom/appsamurai/storyly/config/StorylyProductConfig;)V", "Lcom/appsamurai/storyly/config/StorylyShareConfig;", FirebaseAnalytics.Event.SHARE, "Lcom/appsamurai/storyly/config/StorylyShareConfig;", "getShare$storyly_release", "()Lcom/appsamurai/storyly/config/StorylyShareConfig;", "setShare$storyly_release", "(Lcom/appsamurai/storyly/config/StorylyShareConfig;)V", "Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "network", "Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "getNetwork$storyly_release", "()Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "setNetwork$storyly_release", "(Lcom/appsamurai/storyly/config/StorylyNetworkConfig;)V", "Lcom/appsamurai/storyly/StorylyLayoutDirection;", "layoutDirection", "Lcom/appsamurai/storyly/StorylyLayoutDirection;", "getLayoutDirection$storyly_release", "()Lcom/appsamurai/storyly/StorylyLayoutDirection;", "setLayoutDirection$storyly_release", "(Lcom/appsamurai/storyly/StorylyLayoutDirection;)V", "customParameter", "Ljava/lang/String;", "getCustomParameter$storyly_release", "()Ljava/lang/String;", "setCustomParameter$storyly_release", "Lcom/appsamurai/storyly/util/r;", "", "_labels", "Lcom/appsamurai/storyly/util/r;", "", "_userData", "", "isTestMode", "Z", "isTestMode$storyly_release", "()Z", "setTestMode$storyly_release", "(Z)V", "locale", "getLocale$storyly_release", "setLocale$storyly_release", "country", "getCountry$storyly_release", "setCountry$storyly_release", "language", "getLanguage$storyly_release", "setLanguage$storyly_release", "Lcom/appsamurai/storyly/data/b1;", "storylyStyle", "Lcom/appsamurai/storyly/data/b1;", "getStorylyStyle$storyly_release", "()Lcom/appsamurai/storyly/data/b1;", "setStorylyStyle$storyly_release", "(Lcom/appsamurai/storyly/data/b1;)V", "getFramework$storyly_release", "setFramework$storyly_release", "Lkotlin/Function1;", "Lcom/appsamurai/storyly/data/managers/processing/f;", "onDataUpdate", "Lkotlin/jvm/functions/Function1;", "getOnDataUpdate$storyly_release", "()Lkotlin/jvm/functions/Function1;", "setOnDataUpdate$storyly_release", "(Lkotlin/jvm/functions/Function1;)V", "value", "getLabels", "()Ljava/util/Set;", "setLabels", "(Ljava/util/Set;)V", "labels", "getUserData", "()Ljava/util/Map;", "setUserData", "(Ljava/util/Map;)V", "userData", "Builder"}, k = 1, mv = {1, 5, 1})
public class STRConfig {
    private r<Set<String>> _labels;
    private r<Map<String, String>> _userData;
    private String country;
    private String customParameter;
    private String framework;
    private boolean isTestMode;
    private String language;
    private StorylyLayoutDirection layoutDirection;
    private String locale;
    private StorylyNetworkConfig network;
    private Function1<? super f, Unit> onDataUpdate;
    private StorylyProductConfig product;
    private StorylyShareConfig share;
    private a story;
    private b1 storylyStyle;

    public STRConfig(Builder<?> builder) {
        Intrinsics.checkNotNullParameter(builder, "");
        this.story = builder.getStoryStyling();
        this.product = builder.getProductConfig();
        this.share = builder.getShareConfig();
        this.network = builder.getNetworkConfig();
        this.layoutDirection = builder.getLayoutDirection();
        this.customParameter = builder.getCustomParameter();
        this._labels = new r<>(builder.getLabels$storyly_release());
        this._userData = new r<>(builder.getUserData$storyly_release());
        this.isTestMode = builder.getIsTestMode();
        String locale = builder.getLocale();
        this.locale = locale;
        this.framework = "native";
        List<String> listSplit = locale == null ? null : new Regex("[-_]").split(locale, 2);
        this.language = listSplit != null ? (String) CollectionsKt.firstOrNull((List) listSplit) : null;
        if (listSplit == null || listSplit.size() <= 1) {
            return;
        }
        setCountry$storyly_release((String) CollectionsKt.last((List) listSplit));
    }

    public final Set<String> getLabels() {
        Set<String> setA = this._labels.a();
        if (setA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setA, 10));
        for (String str : setA) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            arrayList.add(StringsKt.trim((CharSequence) lowerCase).toString());
        }
        return CollectionsKt.toSet(arrayList);
    }

    public StoryGroupListOrientation getOrientation$storyly_release() {
        return StoryGroupListOrientation.Horizontal;
    }

    public final Map<String, String> getUserData() {
        return this._userData.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLabels(Set<String> set) {
        r<Set<String>> rVar = this._labels;
        synchronized (rVar) {
            rVar.a = set;
            Unit unit = Unit.INSTANCE;
        }
        Function1<? super f, Unit> function1 = this.onDataUpdate;
        if (function1 != null) {
            function1.invoke(f.StorylyData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUserData(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "");
        r<Map<String, String>> rVar = this._userData;
        synchronized (rVar) {
            rVar.a = map;
            Unit unit = Unit.INSTANCE;
        }
        Function1<? super f, Unit> function1 = this.onDataUpdate;
        if (function1 != null) {
            function1.invoke(f.UserDataUpdate);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\b\u0016\u0018\u0000*\u0010\b\u0000\u0010\u0001*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00028\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00028\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00028\u00002\b\u0010#\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010\fJ\u0015\u0010'\u001a\u00028\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0011@\u0011X\u0090\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\u00020\u00058\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u00109\u001a\u0004\u0018\u00010\t8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\u00020\u00158\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00118\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010P\u001a\u00020\u00198\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010V\u001a\u00020\u001d8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\\\u001a\u00020 8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010#\u001a\u0004\u0018\u00010\t8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b#\u0010:\u001a\u0004\bb\u0010<\"\u0004\bc\u0010>"}, d2 = {"Lcom/appsamurai/storyly/config/STRConfig$Builder;", "T", "", "<init>", "()V", "Lcom/appsamurai/storyly/StorylyLayoutDirection;", "direction", "setLayoutDirection", "(Lcom/appsamurai/storyly/StorylyLayoutDirection;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "", "parameter", "setCustomParameter", "(Ljava/lang/String;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "", "labels", "setLabels", "(Ljava/util/Set;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "", "data", "setUserData", "(Ljava/util/Map;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "", "isTest", "setTestMode", "(Z)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "Lcom/appsamurai/storyly/config/StorylyProductConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "setProductConfig", "(Lcom/appsamurai/storyly/config/StorylyProductConfig;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "Lcom/appsamurai/storyly/config/StorylyShareConfig;", "setShareConfig", "(Lcom/appsamurai/storyly/config/StorylyShareConfig;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "setNetworkConfig", "(Lcom/appsamurai/storyly/config/StorylyNetworkConfig;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "locale", "setLocale", "Lcom/appsamurai/storyly/log/StorylyLogLevel;", FirebaseAnalytics.Param.LEVEL, "setLogLevel", "(Lcom/appsamurai/storyly/log/StorylyLogLevel;)Lcom/appsamurai/storyly/config/STRConfig$Builder;", "Lcom/appsamurai/storyly/config/STRConfig;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/STRConfig;", "Lcom/appsamurai/storyly/config/styling/story/a;", "storyStyling", "Lcom/appsamurai/storyly/config/styling/story/a;", "getStoryStyling$storyly_release", "()Lcom/appsamurai/storyly/config/styling/story/a;", "setStoryStyling$storyly_release", "(Lcom/appsamurai/storyly/config/styling/story/a;)V", "layoutDirection", "Lcom/appsamurai/storyly/StorylyLayoutDirection;", "getLayoutDirection$storyly_release", "()Lcom/appsamurai/storyly/StorylyLayoutDirection;", "setLayoutDirection$storyly_release", "(Lcom/appsamurai/storyly/StorylyLayoutDirection;)V", "customParameter", "Ljava/lang/String;", "getCustomParameter$storyly_release", "()Ljava/lang/String;", "setCustomParameter$storyly_release", "(Ljava/lang/String;)V", "isTestMode", "Z", "isTestMode$storyly_release", "()Z", "setTestMode$storyly_release", "(Z)V", "Ljava/util/Set;", "getLabels$storyly_release", "()Ljava/util/Set;", "setLabels$storyly_release", "(Ljava/util/Set;)V", "userData", "Ljava/util/Map;", "getUserData$storyly_release", "()Ljava/util/Map;", "setUserData$storyly_release", "(Ljava/util/Map;)V", "productConfig", "Lcom/appsamurai/storyly/config/StorylyProductConfig;", "getProductConfig$storyly_release", "()Lcom/appsamurai/storyly/config/StorylyProductConfig;", "setProductConfig$storyly_release", "(Lcom/appsamurai/storyly/config/StorylyProductConfig;)V", "shareConfig", "Lcom/appsamurai/storyly/config/StorylyShareConfig;", "getShareConfig$storyly_release", "()Lcom/appsamurai/storyly/config/StorylyShareConfig;", "setShareConfig$storyly_release", "(Lcom/appsamurai/storyly/config/StorylyShareConfig;)V", "networkConfig", "Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "getNetworkConfig$storyly_release", "()Lcom/appsamurai/storyly/config/StorylyNetworkConfig;", "setNetworkConfig$storyly_release", "(Lcom/appsamurai/storyly/config/StorylyNetworkConfig;)V", "getLocale$storyly_release", "setLocale$storyly_release"}, k = 1, mv = {1, 5, 1})
    public static class Builder<T extends Builder<T>> {
        private String customParameter;
        private boolean isTestMode;
        private Set<String> labels;
        private String locale;
        private a storyStyling = new StorylyStoryStyling.Builder().build();
        private StorylyLayoutDirection layoutDirection = StorylyLayoutDirection.LTR;
        private Map<String, String> userData = MapsKt.emptyMap();
        private StorylyProductConfig productConfig = new StorylyProductConfig.Builder().build();
        private StorylyShareConfig shareConfig = new StorylyShareConfig.Builder().build();
        private StorylyNetworkConfig networkConfig = new StorylyNetworkConfig.Builder().build();

        public STRConfig build() {
            return new STRConfig(this);
        }

        public final T setCustomParameter(String parameter) {
            if (parameter == null || parameter.length() > 200) {
                parameter = null;
            }
            this.customParameter = parameter;
            return this;
        }

        public final T setLogLevel(StorylyLogLevel storylyLogLevel) {
            Intrinsics.checkNotNullParameter(storylyLogLevel, "");
            com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
            Intrinsics.checkNotNullParameter(storylyLogLevel, "");
            com.appsamurai.storyly.log.a.b = storylyLogLevel;
            return this;
        }

        public final void setUserData$storyly_release(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "");
            this.userData = map;
        }

        public final T setUserData(Map<String, String> data) {
            Intrinsics.checkNotNullParameter(data, "");
            this.userData = data;
            return this;
        }

        public final void setTestMode$storyly_release(boolean z) {
            this.isTestMode = z;
        }

        public final T setTestMode(boolean isTest) {
            this.isTestMode = isTest;
            return this;
        }

        public void setStoryStyling$storyly_release(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "");
            this.storyStyling = aVar;
        }

        public final void setShareConfig$storyly_release(StorylyShareConfig storylyShareConfig) {
            Intrinsics.checkNotNullParameter(storylyShareConfig, "");
            this.shareConfig = storylyShareConfig;
        }

        public final T setShareConfig(StorylyShareConfig storylyShareConfig) {
            Intrinsics.checkNotNullParameter(storylyShareConfig, "");
            this.shareConfig = storylyShareConfig;
            return this;
        }

        public final void setProductConfig$storyly_release(StorylyProductConfig storylyProductConfig) {
            Intrinsics.checkNotNullParameter(storylyProductConfig, "");
            this.productConfig = storylyProductConfig;
        }

        public final T setProductConfig(StorylyProductConfig storylyProductConfig) {
            Intrinsics.checkNotNullParameter(storylyProductConfig, "");
            this.productConfig = storylyProductConfig;
            return this;
        }

        public final void setNetworkConfig$storyly_release(StorylyNetworkConfig storylyNetworkConfig) {
            Intrinsics.checkNotNullParameter(storylyNetworkConfig, "");
            this.networkConfig = storylyNetworkConfig;
        }

        public final T setNetworkConfig(StorylyNetworkConfig storylyNetworkConfig) {
            Intrinsics.checkNotNullParameter(storylyNetworkConfig, "");
            this.networkConfig = storylyNetworkConfig;
            return this;
        }

        public final void setLocale$storyly_release(String str) {
            this.locale = str;
        }

        public final T setLocale(String locale) {
            this.locale = locale;
            return this;
        }

        public final void setLayoutDirection$storyly_release(StorylyLayoutDirection storylyLayoutDirection) {
            Intrinsics.checkNotNullParameter(storylyLayoutDirection, "");
            this.layoutDirection = storylyLayoutDirection;
        }

        public final T setLayoutDirection(StorylyLayoutDirection direction) {
            Intrinsics.checkNotNullParameter(direction, "");
            this.layoutDirection = direction;
            return this;
        }

        public final void setLabels$storyly_release(Set<String> set) {
            this.labels = set;
        }

        public final T setLabels(Set<String> labels) {
            this.labels = labels;
            return this;
        }

        public final void setCustomParameter$storyly_release(String str) {
            this.customParameter = str;
        }

        /* JADX INFO: renamed from: isTestMode$storyly_release, reason: from getter */
        public final boolean getIsTestMode() {
            return this.isTestMode;
        }

        public final Map<String, String> getUserData$storyly_release() {
            return this.userData;
        }

        /* JADX INFO: renamed from: getStoryStyling$storyly_release, reason: from getter */
        public a getStoryStyling() {
            return this.storyStyling;
        }

        /* JADX INFO: renamed from: getShareConfig$storyly_release, reason: from getter */
        public final StorylyShareConfig getShareConfig() {
            return this.shareConfig;
        }

        /* JADX INFO: renamed from: getProductConfig$storyly_release, reason: from getter */
        public final StorylyProductConfig getProductConfig() {
            return this.productConfig;
        }

        /* JADX INFO: renamed from: getNetworkConfig$storyly_release, reason: from getter */
        public final StorylyNetworkConfig getNetworkConfig() {
            return this.networkConfig;
        }

        /* JADX INFO: renamed from: getLocale$storyly_release, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        /* JADX INFO: renamed from: getLayoutDirection$storyly_release, reason: from getter */
        public final StorylyLayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        public final Set<String> getLabels$storyly_release() {
            return this.labels;
        }

        /* JADX INFO: renamed from: getCustomParameter$storyly_release, reason: from getter */
        public final String getCustomParameter() {
            return this.customParameter;
        }
    }

    public final void setTestMode$storyly_release(boolean z) {
        this.isTestMode = z;
    }

    public final void setStorylyStyle$storyly_release(b1 b1Var) {
        this.storylyStyle = b1Var;
    }

    public final void setStory$storyly_release(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.story = aVar;
    }

    public final void setShare$storyly_release(StorylyShareConfig storylyShareConfig) {
        Intrinsics.checkNotNullParameter(storylyShareConfig, "");
        this.share = storylyShareConfig;
    }

    public final void setProduct$storyly_release(StorylyProductConfig storylyProductConfig) {
        Intrinsics.checkNotNullParameter(storylyProductConfig, "");
        this.product = storylyProductConfig;
    }

    public final void setOnDataUpdate$storyly_release(Function1<? super f, Unit> function1) {
        this.onDataUpdate = function1;
    }

    public final void setNetwork$storyly_release(StorylyNetworkConfig storylyNetworkConfig) {
        Intrinsics.checkNotNullParameter(storylyNetworkConfig, "");
        this.network = storylyNetworkConfig;
    }

    public final void setLocale$storyly_release(String str) {
        this.locale = str;
    }

    public final void setLayoutDirection$storyly_release(StorylyLayoutDirection storylyLayoutDirection) {
        Intrinsics.checkNotNullParameter(storylyLayoutDirection, "");
        this.layoutDirection = storylyLayoutDirection;
    }

    public final void setLanguage$storyly_release(String str) {
        this.language = str;
    }

    public final void setFramework$storyly_release(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.framework = str;
    }

    public final void setFramework(String framework) {
        Intrinsics.checkNotNullParameter(framework, "");
        this.framework = framework;
    }

    public final void setCustomParameter$storyly_release(String str) {
        this.customParameter = str;
    }

    public final void setCountry$storyly_release(String str) {
        this.country = str;
    }

    /* JADX INFO: renamed from: isTestMode$storyly_release, reason: from getter */
    public final boolean getIsTestMode() {
        return this.isTestMode;
    }

    /* JADX INFO: renamed from: getStorylyStyle$storyly_release, reason: from getter */
    public final b1 getStorylyStyle() {
        return this.storylyStyle;
    }

    /* JADX INFO: renamed from: getStory$storyly_release, reason: from getter */
    public final a getStory() {
        return this.story;
    }

    /* JADX INFO: renamed from: getShare$storyly_release, reason: from getter */
    public final StorylyShareConfig getShare() {
        return this.share;
    }

    /* JADX INFO: renamed from: getProduct$storyly_release, reason: from getter */
    public final StorylyProductConfig getProduct() {
        return this.product;
    }

    public final Function1<f, Unit> getOnDataUpdate$storyly_release() {
        return this.onDataUpdate;
    }

    /* JADX INFO: renamed from: getNetwork$storyly_release, reason: from getter */
    public final StorylyNetworkConfig getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: getLocale$storyly_release, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: getLayoutDirection$storyly_release, reason: from getter */
    public final StorylyLayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    /* JADX INFO: renamed from: getLanguage$storyly_release, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: getFramework$storyly_release, reason: from getter */
    public final String getFramework() {
        return this.framework;
    }

    /* JADX INFO: renamed from: getCustomParameter$storyly_release, reason: from getter */
    public final String getCustomParameter() {
        return this.customParameter;
    }

    /* JADX INFO: renamed from: getCountry$storyly_release, reason: from getter */
    public final String getCountry() {
        return this.country;
    }
}
