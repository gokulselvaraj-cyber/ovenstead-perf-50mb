export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Policy {
  id: string;
  currency: string;
  ratePercent: number;
  note?: string;
  effectiveDate: string;
  customerId: string;
  reasonCode?: string;
  branchCode: string;
  reference: string;
  term?: number;
  dueDate: string;
  externalId: string;
  region?: string;
  accountId: string;
  score: number;
  updatedAt?: string;
  approvedBy: string;
  expiryDate: string;
  limitAmount?: number;
  feeAmount: number;
  riskBand: string;
  status?: string;
  createdAt: string;
  attempts: number;
  amount?: number;
  productCode: string;
  priority: number;
  channel?: string;
  active: boolean;
}
