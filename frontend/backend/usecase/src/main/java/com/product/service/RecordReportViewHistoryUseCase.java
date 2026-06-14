package com.product.service;

import com.product.command.RecordReportViewHistoryCommand;
import com.product.result.ReportViewHistoryResult;

public interface RecordReportViewHistoryUseCase {

    ReportViewHistoryResult record(RecordReportViewHistoryCommand request);
}
