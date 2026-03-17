package com.qualtrics.digital;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.qualtrics.digital.theming.embedded.EmbeddedAppFeedbackTheme;
import com.qualtrics.digital.theming.fonts.FontTheme;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.qualtrics.digital.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
class C0381j {
    String A;
    final ClientCallbackUtils B;
    EmbeddedAppFeedbackTheme C;
    EmbeddedFeedbackCreativeOptions a;
    Context b;
    ThemingUtils c;
    E d;
    BottomSheetDialog e;
    BottomSheetDialog f;
    BottomSheetDialog g;
    int h;
    int i;
    String j;
    String[] l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int[] f230o;
    List p;
    String[] q;
    int r;
    int s;
    C0382k t;
    EmbeddedFeedbackCreativeQuestion u;
    EmbeddedFeedbackCreativeQuestion v;
    EmbeddedFeedbackCreativeQuestion w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    D f231x;
    String y;
    String z;
    int[] k = {R.id.extremely_unhelpful, R.id.somewhat_unhelpful, R.id.neither_helpful_nor_unhelpful, R.id.somewhat_helpful, R.id.extremely_helpful};
    int[] m = {R.id.thumbs_up, R.id.thumbs_down};
    int[] n = {R.id.yes_button, R.id.no_button};

    /* JADX INFO: renamed from: com.qualtrics.digital.j$a */
    class a implements RadioGroup.OnCheckedChangeListener {
        final /* synthetic */ int a;
        final /* synthetic */ View b;

        a(int i, View view) {
            this.a = i;
            this.b = view;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            C0381j.this.a(this.a, i, this.b);
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$b */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.p();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$c */
    class c implements View.OnClickListener {
        final /* synthetic */ int a;

        c(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.b(this.a);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$d */
    class d implements View.OnClickListener {
        final /* synthetic */ int a;

        d(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.b(this.a);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$e */
    class e implements View.OnClickListener {
        final /* synthetic */ BottomSheetDialog a;
        final /* synthetic */ boolean b;

        e(BottomSheetDialog bottomSheetDialog, boolean z) {
            this.a = bottomSheetDialog;
            this.b = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.a(this.a, this.b);
                C0381j.this.o();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$f */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.b(0);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$g */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.b(1);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$h */
    class h implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Button a;

        h(Button button) {
            this.a = button;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C0381j.this.r = this.a.getWidth();
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$i */
    class i implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Button a;
        final /* synthetic */ Button b;

        i(Button button, Button button2) {
            this.a = button;
            this.b = button2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C0381j.this.s = this.a.getWidth();
            C0381j c0381j = C0381j.this;
            int i = c0381j.r;
            int i2 = c0381j.s;
            if (i > i2) {
                this.a.setWidth(i);
            } else {
                this.b.setWidth(i2);
            }
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$j, reason: collision with other inner class name */
    class ViewOnClickListenerC0251j implements View.OnClickListener {
        ViewOnClickListenerC0251j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.b(0);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.qualtrics.digital.j$k */
    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                C0381j.this.b(1);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    C0381j(Context context, EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions, Properties properties, D d2, String str, String str2, String str3, C0382k c0382k, EmbeddedAppFeedbackTheme embeddedAppFeedbackTheme) {
        this.a = embeddedFeedbackCreativeOptions;
        this.b = context;
        F f2 = new F(context);
        this.c = f2;
        this.d = new E(f2);
        this.h = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.i = Resources.getSystem().getDisplayMetrics().widthPixels;
        String string = properties.getString("Q_Language");
        this.j = string;
        if (string == null) {
            this.j = Locale.getDefault().toLanguageTag() != null ? Locale.getDefault().toLanguageTag() : "Default";
        }
        this.j = this.j.toUpperCase();
        this.l = new String[]{context.getResources().getString(R.string.extremely_unhelpful), context.getResources().getString(R.string.somewhat_unhelpful), context.getResources().getString(R.string.neither_helpful_nor_unhelpful), context.getResources().getString(R.string.somewhat_helpful), context.getResources().getString(R.string.extremely_helpful)};
        this.q = new String[]{context.getResources().getString(R.string.thumbs_up), context.getResources().getString(R.string.thumbs_down)};
        this.t = c0382k;
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.multiple_choice_ids);
        this.f230o = new int[typedArrayObtainTypedArray.length()];
        for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
            this.f230o[i2] = typedArrayObtainTypedArray.getResourceId(i2, 0);
        }
        typedArrayObtainTypedArray.recycle();
        this.f231x = d2;
        this.z = str2;
        this.A = str3;
        this.y = str;
        this.B = ClientCallbackUtils.d();
        this.C = embeddedAppFeedbackTheme;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.widget.ImageButton b(android.view.View r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.C0381j.b(android.view.View, java.lang.String, java.lang.String):android.widget.ImageButton");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.widget.ImageButton c(android.view.View r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            android.widget.ImageButton r0 = new android.widget.ImageButton
            android.content.Context r7 = r7.getContext()
            r0.<init>(r7)
            r9.hashCode()
            int r7 = r9.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            switch(r7) {
                case -2097126077: goto L41;
                case -276179548: goto L37;
                case -123347653: goto L2d;
                case 215243466: goto L23;
                case 2093168363: goto L19;
                default: goto L18;
            }
        L18:
            goto L4b
        L19:
            java.lang.String r7 = "SomewhatUnhelpful"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4b
            r7 = r1
            goto L4c
        L23:
            java.lang.String r7 = "ExtremelyUnhelpful"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4b
            r7 = r2
            goto L4c
        L2d:
            java.lang.String r7 = "NeitherHelpfulNorUnhelpful"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4b
            r7 = r3
            goto L4c
        L37:
            java.lang.String r7 = "SomewhatHelpful"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4b
            r7 = r4
            goto L4c
        L41:
            java.lang.String r7 = "ExtremelyHelpful"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4b
            r7 = r5
            goto L4c
        L4b:
            r7 = -1
        L4c:
            if (r7 == 0) goto L74
            if (r7 == r4) goto L6e
            if (r7 == r3) goto L68
            if (r7 == r2) goto L62
            if (r7 == r1) goto L5c
            java.lang.String r7 = "Invalid buttonType received for default emoji"
            com.qualtrics.digital.B.a(r7)
            goto L79
        L5c:
            int r7 = com.qualtrics.digital.R.drawable.somewhat_unhelpful_default_emoji
            r0.setImageResource(r7)
            goto L79
        L62:
            int r7 = com.qualtrics.digital.R.drawable.extremely_unhelpful_default_emoji
            r0.setImageResource(r7)
            goto L79
        L68:
            int r7 = com.qualtrics.digital.R.drawable.neither_helpful_nor_unhelpful_default_emoji
            r0.setImageResource(r7)
            goto L79
        L6e:
            int r7 = com.qualtrics.digital.R.drawable.somewhat_helpful_default_emoji
            r0.setImageResource(r7)
            goto L79
        L74:
            int r7 = com.qualtrics.digital.R.drawable.extremely_helpful_default_emoji
            r0.setImageResource(r7)
        L79:
            r0.setContentDescription(r8)
            int r7 = r6.i
            int r7 = r7 * 5
            int r7 = r7 / 100
            r0.setPadding(r5, r5, r7, r5)
            r0.setBackgroundColor(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.C0381j.c(android.view.View, java.lang.String, java.lang.String):android.widget.ImageButton");
    }

    private void d() {
        LinearLayout linearLayout = (LinearLayout) this.e.findViewById(R.id.icon_view);
        linearLayout.setGravity(17);
        Button buttonA = a((View) linearLayout, EmbeddedFeedbackUtils.getTranslation(this.a.Questions.get(0).Choices.get(0).Display, this.a.Translations, this.j, EmbeddedFeedbackUtils.YES_BUTTON_KEY), true);
        buttonA.setId(this.n[0]);
        buttonA.setOnClickListener(new f());
        Button buttonA2 = a((View) linearLayout, EmbeddedFeedbackUtils.getTranslation(this.a.Questions.get(0).Choices.get(1).Display, this.a.Translations, this.j, EmbeddedFeedbackUtils.NO_BUTTON_KEY), false);
        buttonA2.setId(this.n[1]);
        buttonA2.setOnClickListener(new g());
        buttonA.getViewTreeObserver().addOnGlobalLayoutListener(new h(buttonA));
        buttonA2.getViewTreeObserver().addOnGlobalLayoutListener(new i(buttonA2, buttonA));
        linearLayout.addView(buttonA);
        linearLayout.addView(buttonA2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h() {
        /*
            r6 = this;
            com.qualtrics.digital.EmbeddedFeedbackCreativeOptions r0 = r6.a
            java.util.List<com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion> r0 = r0.Questions
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r0 = (com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion) r0
            java.lang.String r0 = r0.Style
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -2138069019: goto L39;
                case 1991005960: goto L2f;
                case 2004130595: goto L25;
                case 2016643803: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L42
        L1b:
            java.lang.String r1 = "embedded-feedback-question-style-thumbs"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L42
            r1 = r3
            goto L43
        L25:
            java.lang.String r1 = "embedded-feedback-question-style-stars"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L42
            r1 = r4
            goto L43
        L2f:
            java.lang.String r1 = "embedded-feedback-question-style-emoji"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L42
            r1 = r5
            goto L43
        L39:
            java.lang.String r2 = "embedded-feedback-question-style-yes-no"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L42
            goto L43
        L42:
            r1 = -1
        L43:
            if (r1 == 0) goto L5d
            if (r1 == r5) goto L59
            if (r1 == r4) goto L55
            if (r1 == r3) goto L51
            java.lang.String r0 = "Qualtrics: Invalid question style"
            com.qualtrics.digital.B.a(r0)
            return
        L51:
            r6.c()
            return
        L55:
            r6.b()
            return
        L59:
            r6.a()
            return
        L5d:
            r6.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.C0381j.h():void");
    }

    private void i() {
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion = this.a.Questions.get(0);
        this.u = embeddedFeedbackCreativeQuestion;
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestion.QuestionText, this.a.Translations, this.j, EmbeddedFeedbackUtils.MAIN_QUESTION_KEY);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.b, R.style.BottomSheetDialog);
        this.e = bottomSheetDialog;
        bottomSheetDialog.setCancelable(false);
        View viewInflate = ((Activity) this.b).getLayoutInflater().inflate(R.layout.embedded_feedback_initial_question, (ViewGroup) null);
        a(viewInflate, this.e, false);
        Drawable drawable = this.b.getDrawable(R.drawable.embedded_feedback_modal_border);
        drawable.setColorFilter(new PorterDuffColorFilter(this.d.a(this.a) ? this.C.getDialogBackgroundColor(this.c) : ContextCompat.getColor(this.b, R.color.qualtricsDefaultBackground), PorterDuff.Mode.SRC_IN));
        viewInflate.setBackground(drawable);
        TextView textView = (TextView) viewInflate.findViewById(R.id.question_text);
        FontTheme initialQuestion = a(this.a, this.C) ? this.C.getInitialQuestionTheme().getInitialQuestion() : null;
        if (initialQuestion != null) {
            if (initialQuestion.hasDefaultTypeface()) {
                textView.setTypeface(null, 1);
            } else {
                a(textView, initialQuestion.getFontRes());
            }
            textView.setTextSize(2, initialQuestion.getSize());
        } else {
            textView.setTypeface(null, 1);
        }
        textView.setText(translation);
        textView.setTextColor(Color.parseColor(this.a.Questions.get(0).Appearance.QuestionTextColor));
        textView.setContentDescription(translation);
        textView.setLayoutParams(m());
        this.e.setContentView(viewInflate);
        this.e.setTitle(R.string.qualtrics_dialog_text);
        viewInflate.measure(0, 0);
        if (viewInflate.getMeasuredHeight() < ((double) this.h) * 0.3d) {
            viewInflate.getLayoutParams().height = (this.h * 30) / 100;
            viewInflate.requestLayout();
        }
        a(this.e);
    }

    private EditText n() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a(30.0f), 0, a(20.0f), 0);
        EditText editText = new EditText(this.b);
        editText.setId(R.id.other_option_edit_text);
        editText.setHeight(a(40.0f));
        editText.setLayoutParams(layoutParams);
        editText.setEnabled(false);
        editText.setVisibility(0);
        editText.setImeOptions(6);
        editText.setRawInputType(1);
        editText.setBackgroundResource(R.drawable.rounded_rectangle);
        int color = ContextCompat.getColor(this.b, R.color.qualtricsDefaultTextInput);
        int color2 = ContextCompat.getColor(this.b, R.color.qualtricsDefaultTextInputBackground);
        if (this.d.a(this.a)) {
            color = this.C.getMultipleChoiceTheme().getOtherAnswerTextColor(this.c);
            color2 = this.C.getMultipleChoiceTheme().getOtherAnswerBackgroundColor(this.c);
        }
        FontTheme otherAnswerTextFont = a(this.a, this.C) ? this.C.getMultipleChoiceTheme().getOtherAnswerTextFont() : null;
        if (otherAnswerTextFont != null) {
            if (otherAnswerTextFont.hasCustomTypeface()) {
                a(editText, otherAnswerTextFont.getFontRes());
            }
            editText.setTextSize(2, otherAnswerTextFont.getSize());
        }
        editText.setTextColor(color);
        editText.getBackground().setColorFilter(color2, PorterDuff.Mode.SRC_ATOP);
        return editText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        this.B.a();
        Activity activity = (Activity) this.b;
        if (activity instanceof QualtricsEmbeddedFeedbackActivity) {
            activity.finish();
        }
    }

    void f() {
        i();
        h();
    }

    protected void g() {
        this.v = l.a(this.a.Questions);
        this.w = l.b(this.a.Questions);
        View viewL = l();
        Drawable drawable = this.b.getDrawable(R.drawable.embedded_feedback_modal_border);
        drawable.setColorFilter(new PorterDuffColorFilter(this.d.a(this.a) ? this.C.getDialogBackgroundColor(this.c) : ContextCompat.getColor(this.b, R.color.qualtricsDefaultBackground), PorterDuff.Mode.SRC_IN));
        viewL.setBackground(drawable);
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion = this.w;
        if (embeddedFeedbackCreativeQuestion != null) {
            b(viewL, embeddedFeedbackCreativeQuestion);
        }
        a(viewL, this.v);
        a(viewL);
        this.f.setContentView(viewL);
        this.f.setTitle(R.string.qualtrics_dialog_text);
        viewL.measure(0, 0);
        double measuredHeight = viewL.getMeasuredHeight();
        if (measuredHeight < ((double) this.h) * 0.3d) {
            viewL.getLayoutParams().height = (this.h * 30) / 100;
            viewL.requestLayout();
        }
        if (measuredHeight > ((double) this.h) * 0.9d) {
            viewL.getLayoutParams().height = (this.h * 90) / 100;
            viewL.requestLayout();
        }
        this.f.getBehavior().setPeekHeight(this.h);
        a(this.f);
    }

    protected void j() {
        this.w = l.b(this.a.Questions);
        View viewL = l();
        b(viewL, this.w);
        a(viewL);
        this.f.setContentView(viewL);
        this.f.setTitle(R.string.qualtrics_dialog_text);
        Drawable drawable = this.b.getDrawable(R.drawable.embedded_feedback_modal_border);
        drawable.setColorFilter(new PorterDuffColorFilter(this.d.a(this.a) ? this.C.getDialogBackgroundColor(this.c) : ContextCompat.getColor(this.b, R.color.qualtricsDefaultBackground), PorterDuff.Mode.SRC_IN));
        viewL.setBackground(drawable);
        viewL.measure(0, 0);
        if (viewL.getMeasuredHeight() < ((double) this.h) * 0.3d) {
            viewL.getLayoutParams().height = (this.h * 30) / 100;
            viewL.requestLayout();
        }
        this.f.getBehavior().setPeekHeight(this.h);
        a(this.f);
    }

    protected void k() {
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestionD = l.d(this.a.Questions);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.b, R.style.BottomSheetDialog);
        this.g = bottomSheetDialog;
        bottomSheetDialog.setCancelable(false);
        View viewInflate = ((Activity) this.b).getLayoutInflater().inflate(R.layout.embedded_feedback_thank_you_message, (ViewGroup) null);
        a(viewInflate, this.g, false);
        Drawable drawable = this.b.getDrawable(R.drawable.embedded_feedback_modal_border);
        drawable.setColorFilter(new PorterDuffColorFilter(this.d.a(this.a) ? this.C.getDialogBackgroundColor(this.c) : ContextCompat.getColor(this.b, R.color.qualtricsDefaultBackground), PorterDuff.Mode.SRC_IN));
        viewInflate.setBackground(drawable);
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestionD.QuestionText, this.a.Translations, this.j, EmbeddedFeedbackUtils.THANK_YOU_KEY);
        TextView textView = (TextView) viewInflate.findViewById(R.id.thank_you_message);
        FontTheme thankYouTextFont = a(this.a, this.C) ? this.C.getThankYouTheme().getThankYouTextFont() : null;
        if (thankYouTextFont != null) {
            if (thankYouTextFont.hasCustomTypeface()) {
                a(textView, thankYouTextFont.getFontRes());
            } else {
                textView.setTypeface(null, 1);
            }
            textView.setTextSize(2, this.C.getThankYouTheme().getThankYouTextFont().getSize());
        } else {
            textView.setTypeface(null, 1);
        }
        textView.setText(translation);
        textView.setTextColor(Color.parseColor(this.a.Questions.get(0).Appearance.QuestionTextColor));
        textView.setContentDescription(translation);
        textView.setGravity(17);
        this.g.setContentView(viewInflate);
        this.g.setTitle(R.string.qualtrics_dialog_text);
        viewInflate.measure(0, 0);
        if (viewInflate.getMeasuredHeight() < ((double) this.h) * 0.3d) {
            viewInflate.getLayoutParams().height = (this.h * 30) / 100;
            viewInflate.requestLayout();
        }
        a(this.g);
    }

    protected View l() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.b, R.style.BottomSheetDialog);
        this.f = bottomSheetDialog;
        bottomSheetDialog.setCancelable(false);
        View viewInflate = ((Activity) this.b).getLayoutInflater().inflate(R.layout.embedded_feedback_followup_question, (ViewGroup) null);
        a(viewInflate, this.f, true);
        return viewInflate;
    }

    LinearLayout.LayoutParams m() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a(16.0f), a(8.0f), a(16.0f), a(16.0f));
        return layoutParams;
    }

    void p() {
        a(this.f, false);
        e();
        if (l.d(this.a.Questions) != null) {
            k();
        } else {
            o();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void e() {
        /*
            r7 = this;
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r0 = r7.v
            if (r0 == 0) goto L1f
            com.google.android.material.bottomsheet.BottomSheetDialog r0 = r7.f
            int r1 = com.qualtrics.digital.R.id.open_text_input
            android.view.View r0 = r0.findViewById(r1)
            android.widget.EditText r0 = (android.widget.EditText) r0
            com.qualtrics.digital.k r1 = r7.t
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r2 = r7.v
            java.lang.String r2 = r2.SurveyQuestionId
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r1.a(r2, r0)
        L1f:
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r0 = r7.w
            if (r0 == 0) goto La0
            com.google.android.material.bottomsheet.BottomSheetDialog r0 = r7.f
            int r1 = com.qualtrics.digital.R.id.multiple_choice_radio_group
            android.view.View r0 = r0.findViewById(r1)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            com.google.android.material.bottomsheet.BottomSheetDialog r1 = r7.f
            int r0 = r0.getCheckedRadioButtonId()
            android.view.View r0 = r1.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            java.lang.String r1 = "%s"
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L7e
            int r4 = r0.getId()
            int[] r5 = r7.f230o
            int r6 = r5.length
            int r6 = r6 - r3
            r5 = r5[r6]
            if (r4 != r5) goto L7e
            com.google.android.material.bottomsheet.BottomSheetDialog r4 = r7.f
            int r5 = com.qualtrics.digital.R.id.other_option_edit_text
            android.view.View r4 = r4.findViewById(r5)
            android.widget.EditText r4 = (android.widget.EditText) r4
            com.qualtrics.digital.k r5 = r7.t
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r6 = r7.w
            java.lang.String r6 = r6.SurveyQuestionId
            java.lang.Object r0 = r0.getTag()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r0
            java.lang.String r0 = java.lang.String.format(r1, r3)
            android.text.Editable r1 = r4.getText()
            java.lang.String r1 = r1.toString()
            r5.a(r6, r0, r1)
            goto La0
        L7e:
            if (r0 == 0) goto La0
            com.qualtrics.digital.k r4 = r7.t
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r5 = r7.w
            java.lang.String r5 = r5.SurveyQuestionId
            java.lang.Object r0 = r0.getTag()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r0
            java.lang.String r0 = java.lang.String.format(r1, r3)
            r4.a(r5, r0)
        La0:
            com.qualtrics.digital.k r0 = r7.t
            r0.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.C0381j.e():void");
    }

    private void a() {
        ImageButton imageButtonB;
        LinearLayout linearLayout = (LinearLayout) this.e.findViewById(R.id.icon_view);
        for (int i2 = 0; i2 < this.l.length; i2++) {
            if (this.a.Questions.get(0).Appearance.Style.equals(EmbeddedFeedbackUtils.QUESTION_STYLE_DEFAULT)) {
                imageButtonB = c(linearLayout, EmbeddedFeedbackUtils.getFivePointChoiceTranslation(i2, this.l[i2], this.j), EmbeddedFeedbackUtils.FIVE_POINT_QUESTION_OPTIONS[i2]);
            } else {
                imageButtonB = b(linearLayout, EmbeddedFeedbackUtils.getFivePointChoiceTranslation(i2, this.l[i2], this.j), EmbeddedFeedbackUtils.FIVE_POINT_QUESTION_OPTIONS[i2]);
            }
            imageButtonB.setOnClickListener(new c(i2));
            imageButtonB.setId(this.k[i2]);
            linearLayout.addView(imageButtonB);
        }
        linearLayout.setGravity(17);
    }

    private ImageButton a(View view, String str) {
        int color;
        int color2 = Color.parseColor(this.a.Questions.get(0).Appearance.StarsColor);
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = this.b.getResources().getDrawable(R.drawable.star_fill);
        if (this.d.a(this.a)) {
            color = this.C.getDialogBackgroundColor(this.c);
        } else {
            color = ContextCompat.getColor(this.b, R.color.qualtricsDefaultBackground);
        }
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawable.setColorFilter(color, mode);
        Drawable drawable2 = this.b.getResources().getDrawable(R.drawable.star_border);
        drawableArr[1] = drawable2;
        drawable2.setColorFilter(color2, mode);
        ImageButton imageButton = new ImageButton(view.getContext());
        imageButton.setContentDescription(str);
        imageButton.setImageDrawable(new LayerDrawable(drawableArr));
        imageButton.setPadding(0, 0, (this.i * 5) / 100, 0);
        imageButton.setBackgroundColor(0);
        return imageButton;
    }

    private Drawable a(String str, boolean z) {
        String str2;
        String str3;
        if (z) {
            str2 = this.a.Questions.get(0).Appearance.ButtonBorderColor;
        } else {
            str2 = this.a.Questions.get(0).Appearance.NoButtonBorderColor;
        }
        int color = Color.parseColor(str2);
        if (z) {
            str3 = this.a.Questions.get(0).Appearance.ButtonFillColor;
        } else {
            str3 = this.a.Questions.get(0).Appearance.NoButtonFillColor;
        }
        int color2 = Color.parseColor(str3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color2);
        gradientDrawable.setCornerRadius(a(4.0f));
        gradientDrawable.setStroke(a(2.0f), color);
        return gradientDrawable;
    }

    private void c() {
        LinearLayout linearLayout = (LinearLayout) this.e.findViewById(R.id.icon_view);
        linearLayout.setGravity(17);
        ImageButton imageButtonA = a(linearLayout, EmbeddedFeedbackUtils.getThumbsUpTranslation(this.q[0], this.j), EmbeddedFeedbackUtils.THUMBS_UP);
        imageButtonA.setId(this.m[0]);
        imageButtonA.setOnClickListener(new ViewOnClickListenerC0251j());
        linearLayout.addView(imageButtonA);
        ImageButton imageButtonA2 = a(linearLayout, EmbeddedFeedbackUtils.getThumbsDownTranslation(this.q[1], this.j), EmbeddedFeedbackUtils.THUMBS_DOWN);
        imageButtonA2.setId(this.m[1]);
        imageButtonA2.setOnClickListener(new k());
        linearLayout.addView(imageButtonA2);
    }

    private void a(View view, BottomSheetDialog bottomSheetDialog, boolean z) {
        int color;
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.close_button);
        if (this.d.a(this.a)) {
            color = this.C.getCloseButtonColor(this.c);
        } else {
            color = ContextCompat.getColor(this.b, R.color.qualtricsDefaultCloseButton);
        }
        int closeButtonBackgroundColor = this.d.a(this.a) ? this.C.getCloseButtonBackgroundColor(this.c) : 0;
        imageButton.setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
        imageButton.setBackgroundColor(closeButtonBackgroundColor);
        imageButton.setOnClickListener(new e(bottomSheetDialog, z));
        imageButton.setContentDescription(EmbeddedFeedbackUtils.getCloseTranslation("Close", this.j));
    }

    private void b() {
        LinearLayout linearLayout = (LinearLayout) this.e.findViewById(R.id.icon_view);
        int i2 = 0;
        while (true) {
            String[] strArr = this.l;
            if (i2 < strArr.length) {
                ImageButton imageButtonA = a(linearLayout, EmbeddedFeedbackUtils.getFivePointChoiceTranslation(i2, strArr[i2], this.j));
                imageButtonA.setId(this.k[i2]);
                imageButtonA.setOnClickListener(new d(i2));
                linearLayout.addView(imageButtonA);
                i2++;
            } else {
                linearLayout.setGravity(17);
                return;
            }
        }
    }

    private Button a(View view, String str, boolean z) {
        String str2;
        if (z) {
            str2 = this.a.Questions.get(0).Appearance.ButtonTextColor;
        } else {
            str2 = this.a.Questions.get(0).Appearance.NoButtonTextColor;
        }
        int color = Color.parseColor(str2);
        Button button = new Button(view.getContext());
        button.setText(str);
        button.setContentDescription(str);
        button.setTextColor(color);
        FontTheme buttonFontTheme = EmbeddedFeedbackUtils.getButtonFontTheme(this.C, z);
        if (buttonFontTheme != null) {
            if (buttonFontTheme.hasCustomTypeface()) {
                a(button, buttonFontTheme.getFontRes());
            }
            button.setTextSize(2, buttonFontTheme.getSize());
        } else {
            button.setTextSize(16.0f);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = a(10.0f);
        layoutParams.leftMargin = a(10.0f);
        button.setLayoutParams(layoutParams);
        button.setGravity(17);
        button.setPadding(a(12.0f), 0, a(12.0f), 0);
        button.setBackground(a(str, z));
        button.setTransformationMethod(null);
        return button;
    }

    protected void b(View view, EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion) {
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestion.QuestionText, this.a.Translations, this.j, EmbeddedFeedbackUtils.MULTIPLE_CHOICE_QUESTION_KEY);
        int color = Color.parseColor(this.a.Questions.get(0).Appearance.QuestionTextColor);
        int color2 = Color.parseColor(embeddedFeedbackCreativeQuestion.Appearance.RadioButtonFillColor);
        TextView textView = (TextView) view.findViewById(R.id.multiple_choice_question_text);
        textView.setVisibility(0);
        FontTheme questionTextFont = a(this.a, this.C) ? this.C.getMultipleChoiceTheme().getQuestionTextFont() : null;
        if (questionTextFont != null) {
            if (questionTextFont.hasDefaultTypeface()) {
                textView.setTypeface(null, 1);
            } else {
                a(textView, questionTextFont.getFontRes());
            }
            textView.setTextSize(2, questionTextFont.getSize());
        } else {
            textView.setTypeface(null, 1);
        }
        textView.setText(translation);
        textView.setTextColor(color);
        textView.setContentDescription(translation);
        textView.setPadding(0, 0, 0, 10);
        List listA = l.a(embeddedFeedbackCreativeQuestion, this.a.Translations, this.j);
        this.p = new ArrayList();
        RadioGroup radioGroup = (RadioGroup) view.findViewById(R.id.multiple_choice_radio_group);
        radioGroup.setPadding(18, a(10.0f), 0, a(l.c(this.a.Questions)));
        radioGroup.setVisibility(0);
        radioGroup.setOnCheckedChangeListener(new a(color2, view));
        for (int i2 = 0; i2 < listA.size(); i2++) {
            RadioButton radioButtonA = a((String) listA.get(i2), color, color2, Color.parseColor(this.a.Questions.get(0).Appearance.RadioButtonUnselectedCircleColor), this.f230o[i2], i2);
            this.p.add(radioButtonA);
            radioGroup.addView(radioButtonA);
        }
        String strB = l.b(embeddedFeedbackCreativeQuestion, this.a.Translations, this.j);
        if (strB != null) {
            int color3 = Color.parseColor(this.a.Questions.get(0).Appearance.RadioButtonUnselectedCircleColor);
            int[] iArr = this.f230o;
            RadioButton radioButtonA2 = a(strB, color, color2, color3, iArr[iArr.length - 1], listA.size());
            this.p.add(radioButtonA2);
            radioGroup.addView(radioButtonA2);
            radioGroup.addView(n());
        }
    }

    private ImageButton a(View view, String str, String str2) {
        int color = Color.parseColor(this.a.Questions.get(0).Appearance.ThumbUpBorderColor);
        int color2 = Color.parseColor(this.a.Questions.get(0).Appearance.ThumbUpFillColor);
        int color3 = Color.parseColor(this.a.Questions.get(0).Appearance.ThumbDownBorderColor);
        int color4 = Color.parseColor(this.a.Questions.get(0).Appearance.ThumbDownFillColor);
        Drawable[] drawableArr = new Drawable[2];
        ImageButton imageButton = new ImageButton(view.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a(52.0f), a(44.0f));
        if (str2.equals(EmbeddedFeedbackUtils.THUMBS_DOWN)) {
            drawableArr[0] = this.b.getResources().getDrawable(R.drawable.thumbs_down_background);
            drawableArr[1] = this.b.getResources().getDrawable(R.drawable.thumbs_down_border);
            Drawable drawable = drawableArr[0];
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            drawable.setColorFilter(color4, mode);
            drawableArr[1].setColorFilter(color3, mode);
        } else if (str2.equals(EmbeddedFeedbackUtils.THUMBS_UP)) {
            drawableArr[0] = this.b.getResources().getDrawable(R.drawable.thumbs_up_background);
            drawableArr[1] = this.b.getResources().getDrawable(R.drawable.thumbs_up_border);
            Drawable drawable2 = drawableArr[0];
            PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_ATOP;
            drawable2.setColorFilter(color2, mode2);
            drawableArr[1].setColorFilter(color, mode2);
            layoutParams.setMargins(0, 0, a(32.0f), 0);
        }
        imageButton.setContentDescription(str);
        imageButton.setImageDrawable(new LayerDrawable(drawableArr));
        imageButton.setScaleType(ImageView.ScaleType.CENTER);
        imageButton.setLayoutParams(layoutParams);
        imageButton.setBackgroundColor(0);
        return imageButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, View view) {
        EditText editText = (EditText) view.findViewById(R.id.other_option_edit_text);
        if (editText != null) {
            editText.setEnabled(false);
            int[] iArr = this.f230o;
            if (i3 == iArr[iArr.length - 1]) {
                editText.setEnabled(true);
            }
        }
        for (int i4 = 0; i4 < this.p.size(); i4++) {
            RadioButton radioButton = (RadioButton) this.p.get(i4);
            if (radioButton.getId() == i3) {
                if (this.d.a(this.a)) {
                    radioButton.setBackgroundColor(this.C.getMultipleChoiceTheme().getRadioButtonsTheme().getSelectedBackgroundColor(this.c));
                } else {
                    radioButton.setBackgroundColor(i2);
                    radioButton.getBackground().setAlpha(50);
                }
            } else if (this.d.a(this.a)) {
                radioButton.setBackgroundColor(this.C.getDialogBackgroundColor(this.c));
            } else {
                radioButton.setBackgroundColor(ContextCompat.getColor(this.b, R.color.qualtricsDefaultBackground));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        byte b2;
        this.f231x.b(this.y, this.A, this.z);
        byte b3 = 0;
        this.t.a(this.u.SurveyQuestionId, String.format("%s", Integer.valueOf(i2 + 1)));
        String str = this.a.Questions.get(0).Style;
        str.hashCode();
        switch (str.hashCode()) {
            case -2138069019:
                b2 = str.equals(EmbeddedFeedbackUtils.QUESTION_STYLE_YES_NO) ? (byte) 0 : (byte) -1;
                break;
            case -1906615367:
                b2 = str.equals(EmbeddedFeedbackUtils.QUESTION_STYLE_CUSTOM) ? (byte) 1 : (byte) -1;
                break;
            case 1991005960:
                b2 = str.equals(EmbeddedFeedbackUtils.QUESTION_STYLE_EMOJI) ? (byte) 2 : (byte) -1;
                break;
            case 2004130595:
                b2 = str.equals(EmbeddedFeedbackUtils.QUESTION_STYLE_STARS) ? (byte) 3 : (byte) -1;
                break;
            case 2016643803:
                b2 = str.equals(EmbeddedFeedbackUtils.QUESTION_STYLE_THUMBS) ? (byte) 4 : (byte) -1;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            ((Button) this.e.findViewById(this.n[i2])).setBackgroundColor(ColorUtils.FlutterError(Color.parseColor(this.a.Questions.get(0).Appearance.ButtonFillColor), -16777216, 0.3f));
        } else if (b2 != 1 && b2 != 2) {
            if (b2 == 3) {
                int color = Color.parseColor(this.a.Questions.get(0).Appearance.StarsColor);
                for (int i3 = 0; i3 < i2; i3++) {
                    ((LayerDrawable) ((ImageButton) this.e.findViewById(this.k[i3])).getDrawable()).getDrawable(0).setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
                }
            } else if (b2 != 4) {
                B.a("Qualtrics: Invalid question style");
            }
        }
        a(this.e, false);
        String str2 = this.a.Questions.get(0).Choices.get(i2).NextAction;
        str2.hashCode();
        switch (str2.hashCode()) {
            case -1389789403:
                if (!str2.equals(EmbeddedFeedbackUtils.QUESTION_ID_MULTIPLE_CHOICE)) {
                    b3 = -1;
                }
                break;
            case -725698138:
                b3 = str2.equals(EmbeddedFeedbackUtils.QUESTION_ID_THANK_YOU_MESSAGE) ? (byte) 1 : (byte) -1;
                break;
            case -203093748:
                b3 = str2.equals(EmbeddedFeedbackUtils.QUESTION_ID_FOLLOW_UP_QUESTION) ? (byte) 2 : (byte) -1;
                break;
            case 69819:
                b3 = str2.equals(EmbeddedFeedbackUtils.END_QUESTIONS_TAG) ? (byte) 3 : (byte) -1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            j();
            return;
        }
        if (b3 == 1) {
            e();
            k();
        } else {
            if (b3 == 2) {
                g();
                return;
            }
            if (b3 != 3) {
                e();
                o();
                B.a("Qualtrics: Invalid question choice");
            } else {
                e();
                o();
            }
        }
    }

    private RadioButton a(String str, int i2, int i3, int i4, int i5, int i6) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, a(10.0f));
        RadioButton radioButton = new RadioButton(this.b);
        radioButton.setText(str);
        FontTheme textFont = a(this.a, this.C) ? this.C.getMultipleChoiceTheme().getRadioButtonsTheme().getTextFont() : null;
        if (textFont != null) {
            if (textFont.hasCustomTypeface()) {
                a(radioButton, textFont.getFontRes());
            }
            radioButton.setTextSize(2, textFont.getSize());
        } else {
            radioButton.setTextSize(2, 18.0f);
        }
        radioButton.setTextColor(i2);
        radioButton.setId(i5);
        radioButton.setTag(Integer.valueOf(i6));
        radioButton.setLayoutParams(layoutParams);
        radioButton.setButtonTintList(EmbeddedFeedbackUtils.getRadioButtonColorList(i3, i4));
        radioButton.setPadding(0, a(10.0f), 0, a(10.0f));
        return radioButton;
    }

    protected void a(View view) {
        Button button = (Button) view.findViewById(R.id.submit_button);
        EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions = this.a;
        EmbeddedFeedbackSubmitButtonAppearance embeddedFeedbackSubmitButtonAppearance = embeddedFeedbackCreativeOptions.SubmitButtonAppearance;
        button.setText(EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackSubmitButtonAppearance.ButtonText, embeddedFeedbackCreativeOptions.Translations, this.j, EmbeddedFeedbackUtils.SUBMIT_BUTTON_TEXT_KEY));
        FontTheme font = a(this.a, this.C) ? this.C.getSubmitButtonTheme().getFont() : null;
        if (font != null) {
            if (font.hasCustomTypeface()) {
                a(button, font.getFontRes());
            }
            button.setTextSize(2, font.getSize());
        }
        button.setTransformationMethod(null);
        button.setTextColor(Color.parseColor(embeddedFeedbackSubmitButtonAppearance.ButtonTextColor));
        button.setBackgroundColor(Color.parseColor(embeddedFeedbackSubmitButtonAppearance.ButtonFillColor));
        button.setOnClickListener(new b());
    }

    private void a(View view, EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion) {
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestion.QuestionText, this.a.Translations, this.j, EmbeddedFeedbackUtils.FOLLOW_UP_QUESTION_KEY);
        TextView textView = (TextView) view.findViewById(R.id.followup_question_text);
        FontTheme followupQuestionFont = a(this.a, this.C) ? this.C.getFollowupQuestionTheme().getFollowupQuestionFont() : null;
        if (followupQuestionFont != null) {
            if (followupQuestionFont.hasCustomTypeface()) {
                a(textView, followupQuestionFont.getFontRes());
            } else {
                textView.setTypeface(null, 1);
            }
            textView.setTextSize(2, followupQuestionFont.getSize());
        } else {
            textView.setTypeface(null, 1);
        }
        textView.setText(translation);
        textView.setTextColor(Color.parseColor(embeddedFeedbackCreativeQuestion.Appearance.QuestionTextColor));
        textView.setContentDescription(translation);
        textView.setVisibility(0);
        EditText editText = (EditText) view.findViewById(R.id.open_text_input);
        editText.setImeOptions(6);
        editText.setRawInputType(1);
        int color = ContextCompat.getColor(this.b, R.color.qualtricsDefaultTextInput);
        int color2 = ContextCompat.getColor(this.b, R.color.qualtricsDefaultTextInputBackground);
        if (this.d.a(this.a)) {
            color = this.C.getTextInputTheme().getMultilineTextInputColor(this.c);
            color2 = this.C.getTextInputTheme().getMultilineTextInputBackgroundColor(this.c);
        }
        editText.setTextColor(color);
        editText.getBackground().setColorFilter(color2, PorterDuff.Mode.SRC_ATOP);
        editText.setHint(translation);
        FontTheme followupQuestionTextInputFont = a(this.a, this.C) ? this.C.getFollowupQuestionTheme().getFollowupQuestionTextInputFont() : null;
        if (followupQuestionTextInputFont != null) {
            if (followupQuestionTextInputFont.hasCustomTypeface()) {
                a(editText, followupQuestionTextInputFont.getFontRes());
            }
            editText.setTextSize(2, followupQuestionTextInputFont.getSize());
        }
        editText.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BottomSheetDialog bottomSheetDialog, boolean z) {
        if (z) {
            e();
        }
        if (bottomSheetDialog != null) {
            bottomSheetDialog.cancel();
        }
    }

    private int a(float f2) {
        return AbstractC0378g.a(f2, this.b.getResources());
    }

    private Typeface a(int i2) {
        if (i2 == 0) {
            return Typeface.DEFAULT;
        }
        return this.b.getResources().getFont(i2);
    }

    private void a(TextView textView, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            textView.setTypeface(a(i2));
        } else {
            B.b("Qualtrics: Can't retrieve typeface by resource on Android version < 26");
        }
    }

    private boolean a(EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions, EmbeddedAppFeedbackTheme embeddedAppFeedbackTheme) {
        return this.d.a(embeddedFeedbackCreativeOptions) && this.C != null;
    }

    private void a(BottomSheetDialog bottomSheetDialog) {
        if (((Activity) this.b).isFinishing()) {
            return;
        }
        bottomSheetDialog.show();
    }
}
