package com.example.util;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import com.example.BuildConfig;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: SpeechRecognizerHelper.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/example/util/SpeechRecognizerHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "speechRecognizer", "Landroid/speech/SpeechRecognizer;", "_isListening", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isListening", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_recognizedText", "", "recognizedText", "getRecognizedText", "_error", "error", "getError", "startListening", "", "languageCode", "stopListening", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes5.dex */
public final class SpeechRecognizerHelper {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _error;
    private final MutableStateFlow<Boolean> _isListening;
    private final MutableStateFlow<String> _recognizedText;
    private final Context context;
    private final StateFlow<String> error;
    private final StateFlow<Boolean> isListening;
    private final StateFlow<String> recognizedText;
    private SpeechRecognizer speechRecognizer;

    public SpeechRecognizerHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._isListening = StateFlowKt.MutableStateFlow(false);
        this.isListening = FlowKt.asStateFlow(this._isListening);
        this._recognizedText = StateFlowKt.MutableStateFlow("");
        this.recognizedText = FlowKt.asStateFlow(this._recognizedText);
        this._error = StateFlowKt.MutableStateFlow((Object) null);
        this.error = FlowKt.asStateFlow(this._error);
    }

    public final StateFlow<Boolean> isListening() {
        return this.isListening;
    }

    public final StateFlow<String> getRecognizedText() {
        return this.recognizedText;
    }

    public final StateFlow<String> getError() {
        return this.error;
    }

    public static /* synthetic */ void startListening$default(SpeechRecognizerHelper speechRecognizerHelper, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "bn-BD";
        }
        speechRecognizerHelper.startListening(str);
    }

    public final void startListening(String languageCode) {
        String locale;
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        if (!SpeechRecognizer.isRecognitionAvailable(this.context)) {
            this._error.setValue("Speech recognition is not available on this device.");
            return;
        }
        stopListening();
        this._error.setValue((Object) null);
        this._recognizedText.setValue("");
        try {
            SpeechRecognizer createSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this.context);
            createSpeechRecognizer.setRecognitionListener(new RecognitionListener() { // from class: com.example.util.SpeechRecognizerHelper$startListening$1$1
                @Override // android.speech.RecognitionListener
                public void onReadyForSpeech(Bundle params) {
                    MutableStateFlow mutableStateFlow;
                    mutableStateFlow = SpeechRecognizerHelper.this._isListening;
                    mutableStateFlow.setValue(true);
                }

                @Override // android.speech.RecognitionListener
                public void onBeginningOfSpeech() {
                }

                @Override // android.speech.RecognitionListener
                public void onRmsChanged(float rmsdB) {
                }

                @Override // android.speech.RecognitionListener
                public void onBufferReceived(byte[] buffer) {
                }

                @Override // android.speech.RecognitionListener
                public void onEndOfSpeech() {
                    MutableStateFlow mutableStateFlow;
                    mutableStateFlow = SpeechRecognizerHelper.this._isListening;
                    mutableStateFlow.setValue(false);
                }

                @Override // android.speech.RecognitionListener
                public void onError(int errorCode) {
                    MutableStateFlow mutableStateFlow;
                    String errorMsg;
                    MutableStateFlow mutableStateFlow2;
                    mutableStateFlow = SpeechRecognizerHelper.this._isListening;
                    mutableStateFlow.setValue(false);
                    switch (errorCode) {
                        case 2:
                            errorMsg = "Network error during speech recognition.";
                            break;
                        case 3:
                            errorMsg = "Audio recording error.";
                            break;
                        case 7:
                            errorMsg = "No speech recognized. Please try again.";
                            break;
                        default:
                            errorMsg = "Could not capture voice input.";
                            break;
                    }
                    mutableStateFlow2 = SpeechRecognizerHelper.this._error;
                    mutableStateFlow2.setValue(errorMsg);
                }

                @Override // android.speech.RecognitionListener
                public void onResults(Bundle results) {
                    MutableStateFlow mutableStateFlow;
                    MutableStateFlow mutableStateFlow2;
                    mutableStateFlow = SpeechRecognizerHelper.this._isListening;
                    mutableStateFlow.setValue(false);
                    ArrayList matches = results != null ? results.getStringArrayList("results_recognition") : null;
                    ArrayList arrayList = matches;
                    if (!(arrayList == null || arrayList.isEmpty())) {
                        mutableStateFlow2 = SpeechRecognizerHelper.this._recognizedText;
                        String str = matches.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                        mutableStateFlow2.setValue(str);
                    }
                }

                @Override // android.speech.RecognitionListener
                public void onPartialResults(Bundle partialResults) {
                    MutableStateFlow mutableStateFlow;
                    ArrayList matches = partialResults != null ? partialResults.getStringArrayList("results_recognition") : null;
                    ArrayList arrayList = matches;
                    if (!(arrayList == null || arrayList.isEmpty())) {
                        mutableStateFlow = SpeechRecognizerHelper.this._recognizedText;
                        String str = matches.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                        mutableStateFlow.setValue(str);
                    }
                }

                @Override // android.speech.RecognitionListener
                public void onEvent(int eventType, Bundle params) {
                }
            });
            this.speechRecognizer = createSpeechRecognizer;
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            if (StringsKt.startsWith$default(languageCode, "bn", false, 2, (Object) null)) {
                locale = "bn-BD";
            } else {
                locale = Locale.getDefault().toString();
                Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
            }
            intent.putExtra("android.speech.extra.LANGUAGE", locale);
            intent.putExtra("android.speech.extra.PROMPT", "Speak your expense or income (e.g. ৫০০ টাকা গ্রোসারি বিকাশ)");
            SpeechRecognizer speechRecognizer = this.speechRecognizer;
            if (speechRecognizer != null) {
                speechRecognizer.startListening(intent);
            }
        } catch (Exception e) {
            this._isListening.setValue(false);
            this._error.setValue(e.getMessage());
        }
    }

    public final void stopListening() {
        try {
            SpeechRecognizer speechRecognizer = this.speechRecognizer;
            if (speechRecognizer != null) {
                speechRecognizer.stopListening();
            }
            SpeechRecognizer speechRecognizer2 = this.speechRecognizer;
            if (speechRecognizer2 != null) {
                speechRecognizer2.destroy();
            }
        } catch (Exception e) {
        } catch (Throwable th) {
            this.speechRecognizer = null;
            this._isListening.setValue(false);
            throw th;
        }
        this.speechRecognizer = null;
        this._isListening.setValue(false);
    }
}
