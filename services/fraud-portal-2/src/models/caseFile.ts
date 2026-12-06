export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CaseFile {
  id: string;
  effectiveDate: string;
  updatedAt: string;
  note?: string;
  currency: string;
  productCode: string;
  riskBand?: string;
  accountId: string;
  limitAmount: number;
  region?: string;
  expiryDate: string;
  approvedBy: string;
  reference?: string;
  term: number;
  ratePercent: number;
  createdAt?: string;
  score: number;
  feeAmount: number;
  dueDate?: string;
  amount: number;
  reasonCode: string;
  channel?: string;
  customerId: string;
  externalId: string;
  status?: string;
  priority: number;
  attempts: number;
  branchCode?: string;
  active: boolean;
}
