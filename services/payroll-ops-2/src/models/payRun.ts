export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface PayRun {
  id: string;
  expiryDate: string;
  note: string;
  ratePercent?: number;
  reference: string;
  score: number;
  active?: boolean;
  feeAmount: number;
  externalId: string;
  updatedAt?: string;
  limitAmount: number;
  currency: string;
  createdAt?: string;
  reasonCode: string;
  branchCode: string;
  approvedBy?: string;
  amount: number;
  attempts: number;
  term?: number;
  status: string;
  channel: string;
  effectiveDate?: string;
  dueDate: string;
  priority: number;
  productCode?: string;
  riskBand: string;
  region: string;
  accountId?: string;
  customerId: string;
}
