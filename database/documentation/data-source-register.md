
# VIRASAT - Data Source and Licensing Register

## 1. Purpose

This document records the external data sources considered or used by VIRASAT.

No external source may be integrated into the platform until its terms of use and licensing conditions have been reviewed.

## 2. Source Approval Requirements

Before integrating a source, verify:

1. Source name and official website.
2. API or dataset documentation.
3. Licence name and version.
4. Official licence URL.
5. Whether commercial use is permitted.
6. Attribution requirements.
7. Whether data can be stored or cached.
8. Whether redistribution or modification is permitted.
9. API rate limits and usage restrictions.
10. Date of the latest licence review.

## 3. Data Source Register

| Field | Description |
|---|---|
| Source Name | Name of the organisation or provider |
| Dataset/API | Specific dataset or API |
| Official URL | Official source website |
| Licence | Applicable licence |
| Licence URL | Link to licence terms |
| Commercial Use | Allowed / Not Allowed / Unclear |
| Attribution | Required / Not Required |
| Storage Permission | Allowed / Restricted / Unclear |
| Redistribution | Allowed / Restricted / Unclear |
| Rate Limits | Permitted request frequency |
| Last Reviewed | Date of licence review |
| Approval Status | Pending / Approved / Rejected |

## 4. Source Approval Rules

- Only approved sources can be used by automated importers.
- Unclear licensing conditions must be treated as unapproved.
- Sources must be reviewed again if their terms change.
- Attribution must be displayed wherever required.
- Data must retain its original source information.
- Images must have their own licence and attribution records.
- API keys and credentials must not be exposed in frontend code or committed to GitHub.

## 5. Data Quality Rules

- Avoid duplicate destination records.
- Preserve source record identifiers wherever available.
- Record when information was retrieved.
- Verify information before publishing it.
- Keep unverified records unpublished.
- Recheck time-sensitive information before displaying it to visitors.

## 6. Initial Sources to Investigate

These are research candidates, NOT approved integrations.

| Source | Potential Use | Status |
|---|---|---|
| OpenStreetMap | Geographic and location data | Pending review |
| Wikimedia Commons | Destination photographs | Pending review |
| UNESCO | World Heritage information | Pending review |
| Government tourism portals | Official destination information | Pending review |

## 7. Approval History

Record every source review here.

| Source | Review Date | Reviewed By | Decision | Notes |
|---|---|---|---|---|
| None yet | - | - | Pending | No source approved yet |
