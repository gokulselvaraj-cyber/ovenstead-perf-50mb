export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Policy {
  id: string;
  ratePercent: number;
  expiryDate: string;
  limitAmount?: number;
  score: number;
  reference: string;
  feeAmount?: number;
  note: string;
  approvedBy: string;
  riskBand?: string;
  customerId: string;
  externalId: string;
  region?: string;
  status: string;
  effectiveDate: string;
  term?: number;
  productCode: string;
  createdAt: string;
  priority?: number;
  reasonCode: string;
  accountId: string;
  channel?: string;
  active: boolean;
  updatedAt: string;
  dueDate?: string;
  attempts: number;
  branchCode: string;
  currency?: string;
  amount: number;
}
