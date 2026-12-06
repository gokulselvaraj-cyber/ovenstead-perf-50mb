export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CaseFile {
  id: string;
  accountId: string;
  region: string;
  reasonCode?: string;
  score: number;
  approvedBy: string;
  currency?: string;
  expiryDate: string;
  productCode: string;
  term?: number;
  effectiveDate: string;
  createdAt: string;
  ratePercent?: number;
  limitAmount: number;
  channel: string;
  priority?: number;
  riskBand: string;
  attempts: number;
  branchCode?: string;
  status: string;
  amount: number;
  dueDate?: string;
  externalId: string;
  feeAmount: number;
  active?: boolean;
  reference: string;
  note: string;
  customerId?: string;
  updatedAt: string;
}
