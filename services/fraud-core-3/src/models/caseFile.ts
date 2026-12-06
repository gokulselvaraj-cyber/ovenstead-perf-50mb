export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CaseFile {
  id: string;
  channel: string;
  updatedAt: string;
  active?: boolean;
  attempts: number;
  feeAmount: number;
  note?: string;
  status: string;
  productCode: string;
  reasonCode?: string;
  approvedBy: string;
  term: number;
  limitAmount?: number;
  riskBand: string;
  dueDate: string;
  effectiveDate?: string;
  region: string;
  createdAt: string;
  priority?: number;
  score: number;
  externalId: string;
  ratePercent?: number;
  amount: number;
  branchCode: string;
  reference?: string;
  currency: string;
  customerId: string;
  accountId?: string;
  expiryDate: string;
}
