package com.example.image_slider_assignment;

import android.app.Dialog;
import android.content.Context;
import android.widget.ImageView;

public class ImageSliderDialog extends Dialog
{
    ImageView imageView;

    int[] imageIds;
    long delay;
    boolean repeat;

    public ImageSliderDialog(Context context,
                             int[] imageIds,
                             long delay,
                             boolean repeat)
    {
        super(context);

        this.imageIds = imageIds;
        this.delay = delay;
        this.repeat = repeat;

        setContentView(R.layout.dialog_image_slider);

        imageView = findViewById(R.id.imageView);
    }

    @Override
    public void show()
    {
        super.show();

        Thread thread = new Thread()
        {
            @Override
            public void run()
            {
                do
                {
                    for (int i = 0; i < imageIds.length; i++)
                    {
                        final int index = i;

                        imageView.post(new Runnable()
                        {
                            @Override
                            public void run()
                            {
                                imageView.setImageResource(imageIds[index]);
                            }
                        });

                        try
                        {
                            Thread.sleep(delay);
                        }
                        catch (InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                }
                while (repeat);
            }
        };

        thread.start();
    }
}