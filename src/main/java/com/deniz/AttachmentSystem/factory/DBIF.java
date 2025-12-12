package com.deniz.AttachmentSystem.factory;

import com.deniz.AttachmentSystem.model.Message;

public interface DBIF {

    public abstract void saveMsg(Message msg);
}
