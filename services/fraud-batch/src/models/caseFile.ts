export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CaseFile {
  id: string;
  externalId: string;
  reasonCode: string;
  term?: number;
  attempts: number;
  expiryDate: string;
  customerId?: string;
  approvedBy: string;
  updatedAt: string;
  reference?: string;
  status: string;
  channel: string;
  effectiveDate?: string;
  priority: number;
  createdAt: string;
  currency?: string;
  active: boolean;
  region: string;
  accountId?: string;
  branchCode: string;
  note: string;
  feeAmount?: number;
  ratePercent: number;
  productCode: string;
  limitAmount?: number;
  riskBand: string;
  amount: number;
  score?: number;
  dueDate: string;
}
