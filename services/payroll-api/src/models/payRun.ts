export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface PayRun {
  id: string;
  effectiveDate: string;
  customerId: string;
  accountId?: string;
  feeAmount: number;
  term: number;
  status?: string;
  amount: number;
  expiryDate: string;
  reasonCode?: string;
  limitAmount: number;
  createdAt: string;
  externalId?: string;
  approvedBy: string;
  dueDate: string;
  attempts?: number;
  branchCode: string;
  region: string;
  updatedAt?: string;
  productCode: string;
  priority: number;
  active?: boolean;
  note: string;
  currency: string;
  score?: number;
  riskBand: string;
  channel: string;
  ratePercent?: number;
  reference: string;
}
