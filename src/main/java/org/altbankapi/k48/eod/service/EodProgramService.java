package org.altbankapi.k48.eod.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.eod.dto.response.EodProgramDto;
import org.altbankapi.k48.eod.entity.id.EodProgramId;
import org.altbankapi.k48.eod.mapper.EodMapper;
import org.altbankapi.k48.eod.repository.EodProgramRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** End-of-day programs of a branch (PROG_FIN_JOURNEE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EodProgramService {

    private final EodProgramRepository programs;

    /** Programs of one branch, ordered by label. */
    public List<EodProgramDto> getBranchPrograms(String branchCode) {
        String branch = Keys.require(branchCode, "branchCode");
        return programs.findByCodageOrderByLibprogAsc(branch).stream().map(EodMapper::toEodProgramDto).toList();
    }

    /** One program by (reference, branch). */
    public EodProgramDto getProgram(String reference, String branchCode) {
        EodProgramId id = new EodProgramId(Keys.require(reference, "reference"), Keys.require(branchCode, "branchCode"));
        return programs.findById(id).map(EodMapper::toEodProgramDto).orElseThrow(() ->
                new ResourceNotFoundException("EOD program", id.getRefprog() + "/" + id.getCodage()));
    }
}
