export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Withdrawal {
  id: string;
  branchCode: string;
  score: number;
  reasonCode?: string;
  currency: string;
  priority: number;
  riskBand?: string;
  active: boolean;
  note: string;
  accountId?: string;
  reference: string;
  amount: number;
  expiryDate?: string;
  dueDate: string;
  productCode: string;
  limitAmount?: number;
  attempts: number;
  region: string;
  term?: number;
  ratePercent: number;
  channel: string;
  createdAt?: string;
  feeAmount: number;
  customerId: string;
  approvedBy?: string;
  effectiveDate: string;
  status: string;
  updatedAt?: string;
  externalId: string;
}
