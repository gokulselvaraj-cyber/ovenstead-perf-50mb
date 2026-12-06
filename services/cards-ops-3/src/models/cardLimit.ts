export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CardLimit {
  id: string;
  status: string;
  riskBand: string;
  term?: number;
  expiryDate: string;
  priority: number;
  currency?: string;
  feeAmount: number;
  amount: number;
  approvedBy?: string;
  note: string;
  region: string;
  branchCode?: string;
  accountId: string;
  productCode: string;
  customerId?: string;
  attempts: number;
  effectiveDate: string;
  externalId?: string;
  dueDate: string;
  active: boolean;
  createdAt?: string;
  reasonCode: string;
  reference: string;
  limitAmount?: number;
  ratePercent: number;
  updatedAt: string;
  channel?: string;
  score: number;
}
