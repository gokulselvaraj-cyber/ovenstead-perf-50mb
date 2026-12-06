export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Settlement {
  id: string;
  approvedBy: string;
  limitAmount: number;
  status?: string;
  branchCode: string;
  dueDate: string;
  region?: string;
  expiryDate: string;
  updatedAt: string;
  customerId?: string;
  reasonCode: string;
  reference: string;
  createdAt?: string;
  channel: string;
  note: string;
  ratePercent?: number;
  score: number;
  active: boolean;
  amount?: number;
  effectiveDate: string;
  priority: number;
  feeAmount?: number;
  productCode: string;
  attempts: number;
  externalId?: string;
  accountId: string;
  currency: string;
  term?: number;
  riskBand: string;
}
