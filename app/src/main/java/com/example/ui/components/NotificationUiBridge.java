package com.example.ui.components;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.example.model.DebtItem;
import com.example.util.BudgetAlertManager;
import com.example.util.GeneralReminderManager;
import com.example.util.NotificationHelper;
import com.example.viewmodel.TakaPulseViewModel;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final class NotificationUiBridge {
    private NotificationUiBridge() {}

    public static Function3<LazyItemScope, Composer, Integer, Unit> settingsNotificationItem(
            final TakaPulseViewModel viewModel,
            final boolean isBn) {
        return ComposeUiBridge.composable3(0x5a31c901, true,
                new Function3<LazyItemScope, Composer, Integer, Unit>() {
                    @Override
                    public Unit invoke(LazyItemScope scope, Composer c, Integer changed) {
                        SettingsNotificationSection(viewModel, isBn, c, changed == null ? 0 : changed);
                        return Unit.INSTANCE;
                    }
                });
    }

    public static void SettingsNotificationSection(
            final TakaPulseViewModel viewModel,
            final boolean isBn,
            Composer c,
            int changed) {
        if (viewModel == null || c == null) {
            return;
        }
        final Context ctx = ComposeUiBridge.localContext(c);
        final boolean dailyEnabled = ComposeUiBridge.collectBoolState(viewModel.getDailyReminderEnabled(), c);
        final boolean billEnabled = ComposeUiBridge.collectBoolState(viewModel.getBillReminderEnabled(), c);
        final MutableState<Boolean> budgetEnabledState = ComposeUiBridge.rememberMutableBoolean(
                BudgetAlertManager.isBudgetAlertEnabled(ctx), c);
        final boolean budgetEnabled = Boolean.TRUE.equals(budgetEnabledState.getValue());

        final boolean hasNotifPerm = NotificationHelper.INSTANCE.hasNotificationPermission(ctx);
        final boolean canExactAlarm = NotificationHelper.INSTANCE.canScheduleExactAlarms(ctx);

        Modifier rootMod = ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion());
        ComposeUiBridge.column(rootMod, false, ComposeUiBridge.composable3(0x5a31c902, true,
                new Function3<ColumnScope, Composer, Integer, Unit>() {
                    @Override
                    public Unit invoke(ColumnScope col, Composer c2, Integer ch2) {
                        // Section Title
                        String header = isBn ? "নোটিফিকেশন ও রিমাইন্ডার" : "Notifications & Reminders";
                        ComposeUiBridge.text(
                                header,
                                ComposeUiBridge.padding4(ComposeUiBridge.modifierCompanion(), 4f, 16f, 4f, 8f),
                                ComposeUiBridge.colorSlateMutedText(),
                                13,
                                true,
                                c2);

                        // Main Card
                        Modifier cardMod = ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion());
                        ComposeUiBridge.card(
                                cardMod,
                                20f,
                                ComposeUiBridge.colorPureWhite(),
                                1f,
                                ComposeUiBridge.colorCardBorderGray(),
                                ComposeUiBridge.composable3(0x5a31c903, true,
                                        new Function3<ColumnScope, Composer, Integer, Unit>() {
                                            @Override
                                            public Unit invoke(ColumnScope cardCol, Composer c3, Integer ch3) {
                                                Modifier innerMod = ComposeUiBridge.fillMaxWidth(
                                                        ComposeUiBridge.padding4(
                                                                ComposeUiBridge.modifierCompanion(),
                                                                16f, 14f, 16f, 16f));
                                                ComposeUiBridge.column(innerMod, false,
                                                        ComposeUiBridge.composable3(0x5a31c904, true,
                                                                new Function3<ColumnScope, Composer, Integer, Unit>() {
                                                                    @Override
                                                                    public Unit invoke(ColumnScope innerCol, Composer c4, Integer ch4) {
                                                                        if (!hasNotifPerm || !canExactAlarm) {
                                                                            renderPermissionWarningRow(ctx, isBn, hasNotifPerm, canExactAlarm, c4);
                                                                            ComposeUiBridge.horizontalDivider(
                                                                                    ComposeUiBridge.padding4(
                                                                                            ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion()),
                                                                                            0f, 10f, 0f, 10f),
                                                                                    1f,
                                                                                    ComposeUiBridge.colorCardBorderGray(),
                                                                                    c4);
                                                                        }

                                                                        renderToggleRow(
                                                                                ComposeUiBridge.iconNotifications(),
                                                                                isBn ? "দৈনিক রাত ৯টা রিমাইন্ডার" : "Daily 9 PM Reminder",
                                                                                isBn ? "প্রতিদিন রাত ৯টায় খরচ লিখতে মনে করিয়ে দেবে" : "Reminds you every night at 9:00 PM",
                                                                                dailyEnabled,
                                                                                new Function1<Boolean, Unit>() {
                                                                                    @Override
                                                                                    public Unit invoke(Boolean checked) {
                                                                                        NotificationHelper.INSTANCE.createNotificationChannels(ctx);
                                                                                        viewModel.toggleDailyReminder(Boolean.TRUE.equals(checked));
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                },
                                                                                c4);

                                                                        ComposeUiBridge.horizontalDivider(
                                                                                ComposeUiBridge.padding4(
                                                                                        ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion()),
                                                                                        44f, 10f, 0f, 10f),
                                                                                1f,
                                                                                ComposeUiBridge.colorCardBorderGray(),
                                                                                c4);

                                                                        renderToggleRow(
                                                                                ComposeUiBridge.iconSchedule(),
                                                                                isBn ? "বিল পরিশোধের অ্যালার্ট" : "Bill Due Alerts",
                                                                                isBn ? "নির্ধারিত তারিখের ২ দিন আগে সাউন্ডসহ অ্যালার্ট দেবে" : "Alerts 2 days before due date with sound",
                                                                                billEnabled,
                                                                                new Function1<Boolean, Unit>() {
                                                                                    @Override
                                                                                    public Unit invoke(Boolean checked) {
                                                                                        NotificationHelper.INSTANCE.createNotificationChannels(ctx);
                                                                                        viewModel.toggleBillReminder(Boolean.TRUE.equals(checked));
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                },
                                                                                c4);

                                                                        ComposeUiBridge.horizontalDivider(
                                                                                ComposeUiBridge.padding4(
                                                                                        ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion()),
                                                                                        44f, 10f, 0f, 10f),
                                                                                1f,
                                                                                ComposeUiBridge.colorCardBorderGray(),
                                                                                c4);

                                                                        renderToggleRow(
                                                                                ComposeUiBridge.iconAlarmOn(),
                                                                                isBn ? "বাজেট অ্যালার্ট (৮০% ও ১০০%)" : "Budget Alerts (80% & 100%)",
                                                                                isBn ? "বাজেটের ৮০% বা ১০০% স্পর্শ করলে অ্যালার্ট দেবে" : "Notifies when category spending hits 80% or 100%",
                                                                                budgetEnabled,
                                                                                new Function1<Boolean, Unit>() {
                                                                                    @Override
                                                                                    public Unit invoke(Boolean checked) {
                                                                                        boolean on = Boolean.TRUE.equals(checked);
                                                                                        budgetEnabledState.setValue(on);
                                                                                        BudgetAlertManager.setBudgetAlertEnabled(ctx, on);
                                                                                        viewModel.showUserMessage(isBn
                                                                                                ? (on ? "বাজেট অ্যালার্ট চালু হয়েছে" : "বাজেট অ্যালার্ট বন্ধ হয়েছে")
                                                                                                : (on ? "Budget alerts enabled" : "Budget alerts turned off"));
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                },
                                                                                c4);

                                                                        ComposeUiBridge.spacer(
                                                                                ComposeUiBridge.heightDp(ComposeUiBridge.modifierCompanion(), 14f),
                                                                                c4);

                                                                        Modifier btnMod = ComposeUiBridge.heightDp(
                                                                                ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion()),
                                                                                48f);
                                                                        ComposeUiBridge.button(
                                                                                new Function0<Unit>() {
                                                                                    @Override
                                                                                    public Unit invoke() {
                                                                                        NotificationHelper.INSTANCE.createNotificationChannels(ctx);
                                                                                        if (!NotificationHelper.INSTANCE.hasNotificationPermission(ctx)) {
                                                                                            NotificationHelper.INSTANCE.openAppNotificationSettings(ctx);
                                                                                            viewModel.showUserMessage(isBn
                                                                                                    ? "ফোনের সেটিংস থেকে নোটিফিকেশন অনুমতি দিন"
                                                                                                    : "Please allow notifications in phone settings");
                                                                                        } else {
                                                                                            viewModel.sendTestDailyReminder();
                                                                                            viewModel.showUserMessage(isBn
                                                                                                    ? "সাউন্ডসহ টেস্ট নোটিফিকেশন পাঠানো হয়েছে"
                                                                                                    : "Test notification with sound sent");
                                                                                        }
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                },
                                                                                btnMod,
                                                                                ComposeUiBridge.colorEmeraldPrimary(),
                                                                                ComposeUiBridge.colorPureWhite(),
                                                                                14f,
                                                                                ComposeUiBridge.composable3(0x5a31c905, true,
                                                                                        new Function3<RowScope, Composer, Integer, Unit>() {
                                                                                            @Override
                                                                                            public Unit invoke(RowScope rs, Composer c5, Integer ch5) {
                                                                                                ComposeUiBridge.icon(
                                                                                                        ComposeUiBridge.iconPlayArrow(),
                                                                                                        null,
                                                                                                        ComposeUiBridge.sizeDp(ComposeUiBridge.modifierCompanion(), 18f),
                                                                                                        ComposeUiBridge.colorPureWhite(),
                                                                                                        c5);
                                                                                                ComposeUiBridge.spacer(
                                                                                                        ComposeUiBridge.widthDp(ComposeUiBridge.modifierCompanion(), 8f),
                                                                                                        c5);
                                                                                                ComposeUiBridge.text(
                                                                                                        isBn ? "টেস্ট নোটিফিকেশন ও সাউন্ড পাঠান" : "Send Test Notification & Sound",
                                                                                                        ComposeUiBridge.modifierCompanion(),
                                                                                                        ComposeUiBridge.colorPureWhite(),
                                                                                                        14,
                                                                                                        true,
                                                                                                        c5);
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                        }),
                                                                                c4);
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                }),
                                                        c3);
                                                return Unit.INSTANCE;
                                            }
                                        }),
                                c2);
                        return Unit.INSTANCE;
                    }
                }),
                c);
    }

    private static void renderPermissionWarningRow(
            final Context ctx,
            final boolean isBn,
            final boolean hasNotifPerm,
            final boolean canExactAlarm,
            Composer c) {
        final String title = !hasNotifPerm
                ? (isBn ? "নোটিফিকেশন অনুমতি বন্ধ আছে" : "Notifications Permission Off")
                : (isBn ? "সঠিক সময়ে অ্যালার্ম অনুমতি প্রয়োজন" : "Exact Alarm Permission Needed");
        final String sub = isBn
                ? "ঠিক সময়ে সাউন্ডসহ অ্যালার্ট পেতে এখানে ট্যাপ করুন"
                : "Tap here to enable timely alerts & sound";

        Modifier rowMod = ComposeUiBridge.clickable(
                ComposeUiBridge.fillMaxWidth(
                        ComposeUiBridge.padding4(ComposeUiBridge.modifierCompanion(), 0f, 4f, 0f, 4f)),
                new Function0<Unit>() {
                    @Override
                    public Unit invoke() {
                        if (!hasNotifPerm) {
                            NotificationHelper.INSTANCE.openAppNotificationSettings(ctx);
                        } else if (!canExactAlarm) {
                            NotificationHelper.INSTANCE.openExactAlarmSettings(ctx);
                        }
                        return Unit.INSTANCE;
                    }
                });

        ComposeUiBridge.row(rowMod, true, ComposeUiBridge.composable3(0x5a31c906, true,
                new Function3<RowScope, Composer, Integer, Unit>() {
                    @Override
                    public Unit invoke(RowScope rs, Composer c2, Integer ch2) {
                        ComposeUiBridge.icon(
                                ComposeUiBridge.iconWarningAmber(),
                                title,
                                ComposeUiBridge.sizeDp(ComposeUiBridge.modifierCompanion(), 24f),
                                ComposeUiBridge.colorAmberAccent(),
                                c2);
                        ComposeUiBridge.spacer(
                                ComposeUiBridge.widthDp(ComposeUiBridge.modifierCompanion(), 14f),
                                c2);
                        Modifier colMod = rs.weight(ComposeUiBridge.modifierCompanion(), 1f, true);
                        ComposeUiBridge.column(colMod, false, ComposeUiBridge.composable3(0x5a31c907, true,
                                new Function3<ColumnScope, Composer, Integer, Unit>() {
                                    @Override
                                    public Unit invoke(ColumnScope cs, Composer c3, Integer ch3) {
                                        ComposeUiBridge.text(title, ComposeUiBridge.modifierCompanion(),
                                                ComposeUiBridge.colorAmberAccent(), 14, true, c3);
                                        ComposeUiBridge.text(sub, ComposeUiBridge.modifierCompanion(),
                                                ComposeUiBridge.colorSlateMutedText(), 12, false, c3);
                                        return Unit.INSTANCE;
                                    }
                                }), c2);
                        return Unit.INSTANCE;
                    }
                }), c);
    }

    private static void renderToggleRow(
            final ImageVector iconVec,
            final String title,
            final String subtitle,
            final boolean checked,
            final Function1<Boolean, Unit> onCheckedChange,
            Composer c) {
        Modifier rowMod = ComposeUiBridge.fillMaxWidth(
                ComposeUiBridge.padding4(ComposeUiBridge.modifierCompanion(), 0f, 2f, 0f, 2f));
        ComposeUiBridge.row(rowMod, true, ComposeUiBridge.composable3(0x5a31c908, true,
                new Function3<RowScope, Composer, Integer, Unit>() {
                    @Override
                    public Unit invoke(RowScope rs, Composer c2, Integer ch2) {
                        ComposeUiBridge.icon(
                                iconVec,
                                title,
                                ComposeUiBridge.sizeDp(ComposeUiBridge.modifierCompanion(), 22f),
                                ComposeUiBridge.colorEmeraldPrimary(),
                                c2);
                        ComposeUiBridge.spacer(
                                ComposeUiBridge.widthDp(ComposeUiBridge.modifierCompanion(), 14f),
                                c2);
                        Modifier colMod = rs.weight(
                                ComposeUiBridge.padding4(ComposeUiBridge.modifierCompanion(), 0f, 0f, 8f, 0f),
                                1f,
                                true);
                        ComposeUiBridge.column(colMod, false, ComposeUiBridge.composable3(0x5a31c909, true,
                                new Function3<ColumnScope, Composer, Integer, Unit>() {
                                    @Override
                                    public Unit invoke(ColumnScope cs, Composer c3, Integer ch3) {
                                        ComposeUiBridge.text(title, ComposeUiBridge.modifierCompanion(),
                                                ComposeUiBridge.colorDeepSlateText(), 15, true, c3);
                                        ComposeUiBridge.text(subtitle, ComposeUiBridge.modifierCompanion(),
                                                ComposeUiBridge.colorSlateMutedText(), 12, false, c3);
                                        return Unit.INSTANCE;
                                    }
                                }), c2);
                        ComposeUiBridge.switchControl(
                                checked,
                                onCheckedChange,
                                ComposeUiBridge.colorEmeraldPrimary(),
                                c2);
                        return Unit.INSTANCE;
                    }
                }), c);
    }

    public static void DebtReminderActionButton(
            final DebtItem debt,
            final boolean isBn,
            Composer c) {
        if (debt == null || debt.isSettled() || c == null) {
            return;
        }
        final Context ctx = ComposeUiBridge.localContext(c);
        final MutableState<Boolean> showDialogState = ComposeUiBridge.rememberMutableBoolean(false, c);
        final boolean hasReminder = debt.getHasReminder();

        Modifier btnMod = ComposeUiBridge.sizeDp(ComposeUiBridge.modifierCompanion(), 34f);
        ComposeUiBridge.iconButton(
                new Function0<Unit>() {
                    @Override
                    public Unit invoke() {
                        showDialogState.setValue(Boolean.TRUE);
                        return Unit.INSTANCE;
                    }
                },
                btnMod,
                ComposeUiBridge.composable2(0x5a31c910, true,
                        new Function2<Composer, Integer, Unit>() {
                            @Override
                            public Unit invoke(Composer c2, Integer ch2) {
                                ComposeUiBridge.icon(
                                        hasReminder
                                                ? ComposeUiBridge.iconNotificationsActive()
                                                : ComposeUiBridge.iconNotificationsNone(),
                                        isBn ? "রিমাইন্ডার সেট করুন" : "Set reminder",
                                        ComposeUiBridge.sizeDp(ComposeUiBridge.modifierCompanion(), 20f),
                                        hasReminder
                                                ? ComposeUiBridge.colorEmeraldPrimary()
                                                : ComposeUiBridge.colorSlateMutedText(),
                                        c2);
                                return Unit.INSTANCE;
                            }
                        }),
                c);

        if (Boolean.TRUE.equals(showDialogState.getValue())) {
            final long suggestedTimeMillis = computeSuggestedDebtReminderMillis(debt);
            final String timeFormatted = formatMillis(suggestedTimeMillis, isBn);
            final Long existingMillis = debt.getReminderTimeMillis();
            final String statusText;
            if (hasReminder && existingMillis != null && existingMillis > 0L) {
                statusText = isBn
                        ? "বর্তমান অ্যালার্ম: " + formatMillis(existingMillis, true)
                        : "Active alarm: " + formatMillis(existingMillis, false);
            } else {
                statusText = isBn
                        ? "কোনো অ্যালার্ম সেট করা নেই। পরের প্রস্তাবিত সময়: " + timeFormatted
                        : "No alarm scheduled yet. Next suggested time: " + timeFormatted;
            }

            ComposeUiBridge.alertDialog(
                    new Function0<Unit>() {
                        @Override
                        public Unit invoke() {
                            showDialogState.setValue(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }
                    },
                    // confirm button: Schedule / Update Alarm
                    ComposeUiBridge.composable2(0x5a31c911, true,
                            new Function2<Composer, Integer, Unit>() {
                                @Override
                                public Unit invoke(Composer c2, Integer ch2) {
                                    ComposeUiBridge.textButton(
                                            new Function0<Unit>() {
                                                @Override
                                                public Unit invoke() {
                                                    NotificationHelper.INSTANCE.createNotificationChannels(ctx);
                                                    TakaPulseViewModel vm = BudgetAlertManager.getActiveViewModel();
                                                    if (vm != null) {
                                                        vm.scheduleDebtReminder(debt, suggestedTimeMillis);
                                                    } else {
                                                        boolean bn = isBn;
                                                        String sym = "৳";
                                                        boolean isGet = debt.getType() != null && "LENT".equals(debt.getType().name());
                                                        com.example.util.DebtReminderManager.INSTANCE.scheduleDebtReminder(
                                                                ctx,
                                                                debt.getId(),
                                                                debt.getPersonName(),
                                                                debt.getRemainingAmount(),
                                                                sym,
                                                                isGet,
                                                                suggestedTimeMillis,
                                                                bn);
                                                    }
                                                    showDialogState.setValue(Boolean.FALSE);
                                                    return Unit.INSTANCE;
                                                }
                                            },
                                            ComposeUiBridge.composable3(0x5a31c912, true,
                                                    new Function3<RowScope, Composer, Integer, Unit>() {
                                                        @Override
                                                        public Unit invoke(RowScope rs, Composer c3, Integer ch3) {
                                                            ComposeUiBridge.text(
                                                                    hasReminder
                                                                            ? (isBn ? "সময় আপডেট করুন" : "Reschedule")
                                                                            : (isBn ? "অ্যালার্ম চালু করুন" : "Set Reminder"),
                                                                    ComposeUiBridge.modifierCompanion(),
                                                                    ComposeUiBridge.colorEmeraldPrimary(),
                                                                    14,
                                                                    true,
                                                                    c3);
                                                            return Unit.INSTANCE;
                                                        }
                                                    }),
                                            c2);
                                    return Unit.INSTANCE;
                                }
                            }),
                    // dismiss button: Turn Off (if active) or Close
                    ComposeUiBridge.composable2(0x5a31c913, true,
                            new Function2<Composer, Integer, Unit>() {
                                @Override
                                public Unit invoke(Composer c2, Integer ch2) {
                                    ComposeUiBridge.textButton(
                                            new Function0<Unit>() {
                                                @Override
                                                public Unit invoke() {
                                                    if (hasReminder) {
                                                        TakaPulseViewModel vm = BudgetAlertManager.getActiveViewModel();
                                                        if (vm != null) {
                                                            vm.cancelDebtReminder(debt);
                                                        } else {
                                                            com.example.util.DebtReminderManager.INSTANCE.cancelDebtReminder(ctx, debt.getId());
                                                        }
                                                    }
                                                    showDialogState.setValue(Boolean.FALSE);
                                                    return Unit.INSTANCE;
                                                }
                                            },
                                            ComposeUiBridge.composable3(0x5a31c914, true,
                                                    new Function3<RowScope, Composer, Integer, Unit>() {
                                                        @Override
                                                        public Unit invoke(RowScope rs, Composer c3, Integer ch3) {
                                                            ComposeUiBridge.text(
                                                                    hasReminder
                                                                            ? (isBn ? "অ্যালার্ম বন্ধ করুন" : "Turn Off")
                                                                            : (isBn ? "বাতিল" : "Cancel"),
                                                                    ComposeUiBridge.modifierCompanion(),
                                                                    hasReminder
                                                                            ? ComposeUiBridge.colorCoralExpense()
                                                                            : ComposeUiBridge.colorSlateMutedText(),
                                                                    14,
                                                                    true,
                                                                    c3);
                                                            return Unit.INSTANCE;
                                                        }
                                                    }),
                                            c2);
                                    return Unit.INSTANCE;
                                }
                            }),
                    // title
                    ComposeUiBridge.composable2(0x5a31c915, true,
                            new Function2<Composer, Integer, Unit>() {
                                @Override
                                public Unit invoke(Composer c2, Integer ch2) {
                                    ComposeUiBridge.text(
                                            (isBn ? "রিমাইন্ডার: " : "Reminder: ") + debt.getPersonName(),
                                            ComposeUiBridge.modifierCompanion(),
                                            ComposeUiBridge.colorDeepSlateText(),
                                            17,
                                            true,
                                            c2);
                                    return Unit.INSTANCE;
                                }
                            }),
                    // body text + Test Debt Alert button
                    ComposeUiBridge.composable2(0x5a31c916, true,
                            new Function2<Composer, Integer, Unit>() {
                                @Override
                                public Unit invoke(Composer c2, Integer ch2) {
                                    ComposeUiBridge.column(ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion()), false,
                                            ComposeUiBridge.composable3(0x5a31c917, true,
                                                    new Function3<ColumnScope, Composer, Integer, Unit>() {
                                                        @Override
                                                        public Unit invoke(ColumnScope cs, Composer c3, Integer ch3) {
                                                            ComposeUiBridge.text(
                                                                    statusText,
                                                                    ComposeUiBridge.modifierCompanion(),
                                                                    ComposeUiBridge.colorSlateMutedText(),
                                                                    13,
                                                                    false,
                                                                    c3);
                                                            ComposeUiBridge.spacer(
                                                                    ComposeUiBridge.heightDp(ComposeUiBridge.modifierCompanion(), 12f),
                                                                    c3);
                                                            ComposeUiBridge.button(
                                                                    new Function0<Unit>() {
                                                                        @Override
                                                                        public Unit invoke() {
                                                                            NotificationHelper.INSTANCE.createNotificationChannels(ctx);
                                                                            TakaPulseViewModel vm = BudgetAlertManager.getActiveViewModel();
                                                                            if (vm != null) {
                                                                                vm.sendTestDebtReminder(debt);
                                                                            }
                                                                            showDialogState.setValue(Boolean.FALSE);
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    },
                                                                    ComposeUiBridge.heightDp(
                                                                            ComposeUiBridge.fillMaxWidth(ComposeUiBridge.modifierCompanion()),
                                                                            42f),
                                                                    ComposeUiBridge.colorEmeraldPrimary(),
                                                                    ComposeUiBridge.colorPureWhite(),
                                                                    12f,
                                                                    ComposeUiBridge.composable3(0x5a31c918, true,
                                                                            new Function3<RowScope, Composer, Integer, Unit>() {
                                                                                @Override
                                                                                public Unit invoke(RowScope rs, Composer c4, Integer ch4) {
                                                                                    ComposeUiBridge.text(
                                                                                            isBn ? "এখনই টেস্ট অ্যালার্ট পাঠান" : "Send Test Alert Now",
                                                                                            ComposeUiBridge.modifierCompanion(),
                                                                                            ComposeUiBridge.colorPureWhite(),
                                                                                            13,
                                                                                            true,
                                                                                            c4);
                                                                                    return Unit.INSTANCE;
                                                                                }
                                                                            }),
                                                                    c3);
                                                            return Unit.INSTANCE;
                                                        }
                                                    }),
                                            c2);
                                    return Unit.INSTANCE;
                                }
                            }),
                    c);
        }
    }

    private static long computeSuggestedDebtReminderMillis(DebtItem debt) {
        long now = System.currentTimeMillis();
        Calendar cal = Calendar.getInstance();
        Long due = debt.getDueDate();
        if (due != null && due > now) {
            cal.setTimeInMillis(due);
            cal.set(Calendar.HOUR_OF_DAY, 9);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            if (cal.getTimeInMillis() > now + 60_000L) {
                return cal.getTimeInMillis();
            }
        }
        cal.setTimeInMillis(now);
        cal.add(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 9);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    private static String formatMillis(long millis, boolean isBn) {
        Locale loc = isBn ? Locale.forLanguageTag("bn-BD") : Locale.getDefault();
        return new SimpleDateFormat("dd MMM, hh:mm a", loc).format(new Date(millis));
    }
}
