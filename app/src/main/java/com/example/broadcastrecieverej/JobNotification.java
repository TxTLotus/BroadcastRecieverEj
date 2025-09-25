package com.example.broadcastrecieverej;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Looper;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;


public class JobNotification extends JobService {
    Executor executor = Executors.newSingleThreadExecutor();
    @Override
    public boolean onStartJob(JobParameters params) {
//        Thread backgroundThread = new Thread(new Runnable() {
//            @Override
//            public void run() {
//                try
//                {
//                    Thread.sleep(3000);
//                }
//                catch (InterruptedException e)
//                {
//                    Log.e("JobNotificationStatus", "Hilo interrumpido, hubo error");
//                }
//
//                Handler handler = new Handler(Looper.getMainLooper());
//                handler.post(new Runnable() {
//                    @Override
//                    public void run() {
//                        Toast.makeText(JobNotification.this, "JobNotification ejecutado!", Toast.LENGTH_SHORT).show();
//                    }
//                });
//
//                jobFinished(params, false);
//            }
//        });
//        backgroundThread.start();

        executor.execute(() -> {;
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Log.e("JobNotificationStatus", "Hilo interrumpido, hubo error");
            }

            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(() -> Toast.makeText(JobNotification.this, "JobNotification ejecutado!", Toast.LENGTH_SHORT).show());

            jobFinished(params, false);
        });

        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}
