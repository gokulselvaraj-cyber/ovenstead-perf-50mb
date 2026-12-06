export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface IdentityCheck {
  id: string;
  approvedBy: string;
  riskBand: string;
  priority?: number;
  updatedAt: string;
  attempts: number;
  currency?: string;
  limitAmount: number;
  externalId: string;
  ratePercent?: number;
  accountId: string;
  score: number;
  dueDate?: string;
  active: boolean;
  channel: string;
  term?: number;
  region: string;
  expiryDate: string;
  createdAt?: string;
  reference: string;
  feeAmount: number;
  productCode?: string;
  customerId: string;
  branchCode: string;
  note?: string;
  reasonCode: string;
  status: string;
  effectiveDate?: string;
  amount: number;
}
