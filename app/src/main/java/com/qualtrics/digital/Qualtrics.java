package com.qualtrics.digital;

import android.content.Context;
import android.content.Intent;
import com.qualtrics.digital.A;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class Qualtrics {
    private static Qualtrics f;
    protected u d = null;
    private final A e = new A();
    public Properties properties = Properties.instance(null);
    QualtricsWebviewTheme a = new QualtricsWebviewTheme(R.drawable.ic_close_black_24dp);
    QualtricsTheme b = QualtricsTheme.buildDefaultQualtricsTheme();
    ScheduledExecutorService c = Executors.newScheduledThreadPool(2);

    private Qualtrics() {
    }

    private void a(String str) {
    }

    private boolean a(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        return Pattern.compile(String.format(Locale.US, "%s_[0-9a-zA-Z]{11,15}", str)).matcher(str2).matches();
    }

    public boolean displayTarget(Context context, String str) {
        return displayTarget(context, str, 0, false);
    }

    public void evaluateIntercept(final String str, final IQualtricsCallback iQualtricsCallback) {
        this.c.execute(new Runnable() { // from class: com.qualtrics.digital.Qualtrics$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(iQualtricsCallback, str);
            }
        });
    }

    public void evaluateProject(final IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback) {
        this.c.execute(new Runnable() { // from class: com.qualtrics.digital.Qualtrics$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(iQualtricsProjectEvaluationCallback);
            }
        });
    }

    public String getQualtricsContactId(String str) {
        return ClientSideInterceptUtils.f().getQTouchpoint(str);
    }

    @Deprecated
    public void initialize(String str, String str2, String str3, Context context) {
        initialize(str, str2, str3, context, null);
    }

    public void initializeProject(String str, String str2, Context context) {
        initializeProject(str, str2, null, context, null);
    }

    public void registerViewVisit(String str) {
        try {
            ViewCounter.instance().a(str);
        } catch (Throwable th) {
            AbstractC0374c.a(th);
        }
    }

    public void resetTimer() {
        DurationTimer.instance().start();
    }

    public void resetViewCounter() {
        ViewCounter.instance().a();
    }

    public void setCustomNetworkRequestInterceptor(IQualtricsRequestInterceptor iQualtricsRequestInterceptor) {
        RequestInterceptorProvider.getInstance().setRequestHandler(iQualtricsRequestInterceptor);
    }

    public void setEmbeddedFeedbackDialogCloseListener(IQualtricsEmbeddedFeedbackDialogCloseListener iQualtricsEmbeddedFeedbackDialogCloseListener) {
        ClientCallbackUtils.d().a(iQualtricsEmbeddedFeedbackDialogCloseListener);
    }

    public void setLogLevel(QualtricsLogLevel qualtricsLogLevel) {
        B.a(qualtricsLogLevel);
    }

    public static Qualtrics instance() {
        if (f == null) {
            f = new Qualtrics();
        }
        return f;
    }

    public boolean display(Context context, int i, boolean z) {
        try {
            u uVar = this.d;
            if (uVar != null) {
                return uVar.a(context, i, z);
            }
            return false;
        } catch (Throwable th) {
            AbstractC0374c.a(th);
            return false;
        }
    }

    public boolean displayIntercept(Context context, String str, int i, boolean z) {
        try {
            u uVar = this.d;
            if (uVar != null) {
                return uVar.a(context, str, i, z);
            }
            return false;
        } catch (Throwable th) {
            AbstractC0374c.a(th);
            return false;
        }
    }

    public boolean displayTarget(Context context, String str, boolean z) {
        return displayTarget(context, str, 0, z);
    }

    @Deprecated
    public void evaluateTargetingLogic(IQualtricsCallback iQualtricsCallback) {
        try {
            u uVar = this.d;
            if (uVar != null) {
                uVar.a(iQualtricsCallback);
            } else {
                iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, SDK has not been initialized")));
            }
        } catch (Throwable th) {
            AbstractC0374c.a(th);
        }
    }

    public ArrayList<String> getInitializedIntercepts() {
        u uVar = this.d;
        return uVar != null ? uVar.c() : new ArrayList<>();
    }

    public ArrayList<String> getPassingIntercepts() {
        u uVar = this.d;
        return uVar != null ? uVar.e() : new ArrayList<>();
    }

    public boolean hide() {
        try {
            u uVar = this.d;
            if (uVar == null) {
                return false;
            }
            uVar.f();
            return true;
        } catch (Throwable th) {
            AbstractC0374c.a(th);
            return false;
        }
    }

    @Deprecated
    public void initialize(String str, String str2, String str3, Context context, final IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        try {
            if (!a("ZN", str2)) {
                a("zone ID");
                if (iQualtricsInitializationCallback != null) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Invalid Zone ID"));
                    return;
                }
                return;
            }
            if (!a("SI", str3)) {
                a("intercept ID");
                if (iQualtricsInitializationCallback != null) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Invalid Intercept ID"));
                    return;
                }
                return;
            }
            if (str == null) {
                a("brand ID");
                if (iQualtricsInitializationCallback != null) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Invalid Brand ID"));
                    return;
                }
                return;
            }
            DurationTimer.instance().start();
            QualtricsNotificationManager.a(context);
            this.properties.setContext(context);
            this.d = new u(str, str2, str3, context, SDKUtils.b(), ClientCallbackUtils.d(), ClientSideInterceptUtils.f(), this.c);
            if (iQualtricsInitializationCallback != null) {
                this.c.execute(new Runnable() { // from class: com.qualtrics.digital.Qualtrics$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(iQualtricsInitializationCallback);
                    }
                });
            } else {
                this.c.execute(new Runnable() { // from class: com.qualtrics.digital.Qualtrics$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a();
                    }
                });
            }
        } catch (Throwable th) {
            AbstractC0374c.a(th);
        }
    }

    public void initializeProject(String str, String str2, Context context, IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        initializeProject(str, str2, null, context, iQualtricsProjectInitializationCallback);
    }

    public boolean displayTarget(Context context, String str, int i, boolean z) {
        if (context == null || str == null) {
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) QualtricsSurveyActivity.class);
        intent.putExtra("targetURL", str);
        intent.putExtra("autoCloseAtEndOfSurvey", z);
        intent.setFlags(268435456);
        intent.putExtra("layoutFlags", i);
        context.startActivity(intent);
        return true;
    }

    public void initializeProject(String str, String str2, String str3, Context context) {
        initializeProject(str, str2, str3, context, null);
    }

    public /* synthetic */ void a(IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        this.d.a(iQualtricsInitializationCallback);
    }

    public void initializeProject(String str, String str2, String str3, Context context, final IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        A a = this.e;
        A.a aVar = A.a.INITIALIZE_PROJECT;
        if (a.b(aVar)) {
            HashMap map = new HashMap();
            map.put("Error", new InitializationResult(Boolean.FALSE, "Initialization is already running"));
            if (iQualtricsProjectInitializationCallback != null) {
                iQualtricsProjectInitializationCallback.run(map);
                return;
            }
            return;
        }
        this.e.a(aVar);
        final IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback2 = new IQualtricsProjectInitializationCallback() { // from class: com.qualtrics.digital.Qualtrics$$ExternalSyntheticLambda2
            @Override // com.qualtrics.digital.IQualtricsProjectInitializationCallback
            public final void run(Map map2) {
                this.f$0.a(iQualtricsProjectInitializationCallback, map2);
            }
        };
        try {
            if (!a("ZN", str2)) {
                a("zone ID");
                HashMap map2 = new HashMap();
                map2.put("Error", new InitializationResult(Boolean.FALSE, "Invalid Zone ID"));
                iQualtricsProjectInitializationCallback2.run(map2);
                return;
            }
            if (str == null) {
                a("brand ID");
                HashMap map3 = new HashMap();
                map3.put("Error", new InitializationResult(Boolean.FALSE, "Invalid Brand ID"));
                iQualtricsProjectInitializationCallback2.run(map3);
                return;
            }
            if (str3 != null && str3.isEmpty()) {
                str3 = null;
            }
            DurationTimer.instance().start();
            QualtricsNotificationManager.a(context);
            this.properties.setContext(context);
            this.d = new u(str, str2, context, SDKUtils.b(), ClientCallbackUtils.d(), ClientSideInterceptUtils.f(), this.c, str3);
            this.c.execute(new Runnable() { // from class: com.qualtrics.digital.Qualtrics$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(iQualtricsProjectInitializationCallback2);
                }
            });
        } catch (Throwable th) {
            this.e.c(A.a.INITIALIZE_PROJECT);
            AbstractC0374c.a(th);
        }
    }

    public /* synthetic */ void a() {
        this.d.h();
    }

    public /* synthetic */ void a(IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback, Map map) {
        if (iQualtricsProjectInitializationCallback != null) {
            iQualtricsProjectInitializationCallback.run(map);
        }
        this.e.c(A.a.INITIALIZE_PROJECT);
    }

    public boolean display(Context context) {
        return display(context, 0, false);
    }

    public boolean displayIntercept(Context context, String str) {
        return displayIntercept(context, str, 0, false);
    }

    public boolean display(Context context, boolean z) {
        return display(context, 0, z);
    }

    public boolean displayIntercept(Context context, String str, int i) {
        return displayIntercept(context, str, i, false);
    }

    public /* synthetic */ void a(IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        this.d.a(iQualtricsProjectInitializationCallback);
    }

    public /* synthetic */ void a(IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback) {
        u uVar;
        try {
            if (this.e.a(A.a.INITIALIZE_PROJECT, 5) && (uVar = this.d) != null) {
                uVar.k.a(iQualtricsProjectEvaluationCallback);
                this.d.b();
            } else {
                TargetingResult targetingResult = new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, SDK has not been initialized"));
                HashMap map = new HashMap();
                map.put("Error", targetingResult);
                iQualtricsProjectEvaluationCallback.run(map);
            }
        } catch (Throwable th) {
            AbstractC0374c.a(th);
        }
    }

    public /* synthetic */ void a(IQualtricsCallback iQualtricsCallback, String str) {
        u uVar;
        try {
            if (this.e.a(A.a.INITIALIZE_PROJECT, 5) && (uVar = this.d) != null) {
                uVar.k.a(iQualtricsCallback);
                this.d.a(str);
            } else {
                iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, SDK has not been initialized")));
            }
        } catch (Throwable th) {
            AbstractC0374c.a(th);
        }
    }

    public void setWebviewTheme(QualtricsWebviewTheme qualtricsWebviewTheme) {
        this.a = qualtricsWebviewTheme;
    }

    public void setCreativeTheme(QualtricsTheme qualtricsTheme) {
        this.b = qualtricsTheme;
    }

    public QualtricsWebviewTheme getWebviewTheme() {
        return this.a;
    }

    public QualtricsTheme getCreativeTheme() {
        return this.b;
    }
}
